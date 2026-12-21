"use client"

import { useState, useEffect } from "react"
import { useSearchParams } from "next/navigation"
import { Card, CardContent } from "@/components/ui/card"
import { Badge } from "@/components/ui/badge"
import { PlayIcon } from "lucide-react"
import { EnergyChart } from "@/components/energy-chart"
import { Sidebar } from "@/components/sidebar"

interface EnergyData {
  unit: string
  samples: number
  min: number
  max: number
  mean: number
  std: number
  percentiles: {
    p25: number
    p50: number
    p75: number
    p90: number
    p95: number
    p99: number
  }
  consumption: number
}

interface MeasurementData {
  timer_start: string
  timer_end: string
  withBaseline?: Record<string, EnergyData>
  withoutBaseline?: Record<string, EnergyData>
}

interface ApiResponse {
  results: Array<{
    id: number
    session_id: string
    repository: string
    branch: string
    workflow_id: string
    workflow_name: string
    commit_hash: string
    method: string
    json_path: string
    created_at: string
    content: {
      baseline?: MeasurementData
      aggregate?: MeasurementData
      [key: string]: any
    }
  }>
}

export default function Dashboard() {
  const searchParams = useSearchParams()
  const [data, setData] = useState<ApiResponse | null>(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    const repo = searchParams.get("repo")
    const branch = searchParams.get("branch")
    const workflow = searchParams.get("workflow")
    const start_date = searchParams.get("start_date")
    const end_date = searchParams.get("end_date")

    if (repo && branch && workflow && start_date && end_date) {
      fetchData({ repo, branch, workflow, start_date, end_date })
    }
  }, [searchParams])

  const fetchData = async (params: {
    repo: string
    branch: string
    workflow: string
    start_date: string
    end_date: string
  }) => {
    setLoading(true)
    setError(null)

    try {
      const queryParams = new URLSearchParams(params)
      const response = await fetch(`http://172.24.106.9:5000/wattsci?${queryParams}`)

      if (!response.ok) {
        throw new Error("Failed to fetch data")
      }

      const result: ApiResponse = await response.json()
      setData(result)
    } catch (err) {
      setError(err instanceof Error ? err.message : "An error occurred")
    } finally {
      setLoading(false)
    }
  }

  const getMetricsFromData = (dataSection: any): string[] => {
    if (!dataSection) return []
    return Object.keys(dataSection).filter((key) => key.startsWith("power/energy-"))
  }

  const renderChartsSection = (dataSection: any, tagName: string) => {
    if (!dataSection) return null

    const metrics = getMetricsFromData(dataSection)
    if (metrics.length === 0) return null

    return (
      <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
        {metrics.map((metric) => (
          <EnergyChart
            key={`${tagName}-${metric}`}
            data={{ [tagName]: { [metric]: dataSection[metric] } }}
            title={metric}
            metricKey={metric}
            tagName={tagName}
          />
        ))}
      </div>
    )
  }

  return (
    <div className="flex h-screen bg-gray-50">
      <Sidebar />

      <div className="flex-1 flex flex-col overflow-hidden">
        <header className="bg-white border-b border-gray-200 px-6 py-4">
          <div className="flex items-center justify-between">
            <h1 className="text-2xl font-semibold text-gray-900">WattSci Dashboard</h1>
            <Badge variant="secondary" className="bg-green-100 text-green-800">
              <PlayIcon className="w-3 h-3 mr-1" />
              Active
            </Badge>
          </div>
        </header>

        <main className="flex-1 overflow-auto p-6">
          <div className="max-w-full mx-auto space-y-8">
            {loading && (
              <Card>
                <CardContent className="pt-6">
                  <p className="text-center text-gray-600">Loading data...</p>
                </CardContent>
              </Card>
            )}

            {error && (
              <Card className="border-red-200 bg-red-50">
                <CardContent className="pt-6">
                  <p className="text-red-600">Error: {error}</p>
                </CardContent>
              </Card>
            )}

            {!data && !loading && !error && (
              <Card>
                <CardContent className="pt-6">
                  <p className="text-center text-gray-600">
                    Add query parameters to the URL to fetch data:
                    <br />
                    <code className="text-sm bg-gray-100 px-2 py-1 rounded mt-2 inline-block">
                      ?repo=my-repo&branch=main&workflow=WF-001&start_date=2024-01-01&end_date=2024-01-31
                    </code>
                  </p>
                </CardContent>
              </Card>
            )}

            {data && data.results && data.results.length > 0 && (
              <div className="space-y-8">
                {data.results[0]?.content?.aggregate?.withBaseline &&
                  renderChartsSection(data.results[0].content.aggregate.withBaseline, "Aggregate withBaseline")}

                {data.results[0]?.content?.aggregate?.withoutBaseline &&
                  renderChartsSection(data.results[0].content.aggregate.withoutBaseline, "Aggregate withoutBaseline")}
              </div>
            )}
          </div>
        </main>
      </div>
    </div>
  )
}
