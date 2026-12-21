"use client"

import { useState, useEffect, useCallback } from "react"
import { useSearchParams } from "next/navigation"
import { Card, CardContent } from "@/components/ui/card"
import { ConsumptionChart } from "@/components/consumption-chart"
import { Loader2, AlertCircle } from "lucide-react"

interface RawConsumptionResult {
  id: number
  session_id: string
  commit_hash: string
  workflow_id: string
  created_at: string
  withBaseline: Record<string, number | null>
  withoutBaseline: Record<string, number | null>
}

interface ApiResponse {
  results: RawConsumptionResult[]
}

interface TransformedConsumptionDataPoint {
  created_at: string
  workflow_id: string
  commit_hash: string
  coresWithBaseline?: number
  pkgWithBaseline?: number
  coresWithoutBaseline?: number
  pkgWithoutBaseline?: number
}

export default function ConsumptionPage() {
  const searchParams = useSearchParams()
  const [data, setData] = useState<TransformedConsumptionDataPoint[]>([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const repo = searchParams.get("repo")
  const branch = searchParams.get("branch")

  const fetchConsumptionData = useCallback(async (params: { repo: string; branch: string }) => {
    setLoading(true)
    setError(null)
    setData([])

    try {
      const queryParams = new URLSearchParams(params)
      const response = await fetch(`http://172.24.106.9:5000/wattsci/consumption?${queryParams}`)

      if (!response.ok) {
        throw new Error("Failed to fetch consumption data")
      }

      const result: ApiResponse = await response.json()

      const transformedData: TransformedConsumptionDataPoint[] = result.results
        .map((item) => {
          const transformed: TransformedConsumptionDataPoint = {
            created_at: item.created_at,
            workflow_id: item.workflow_id || "N/A",
            commit_hash: item.commit_hash ? item.commit_hash.substring(0, 8) : "N/A",
          }

          if (
            item.withBaseline?.["power/energy-cores/"] !== null &&
            item.withBaseline?.["power/energy-cores/"] !== undefined
          ) {
            transformed.coresWithBaseline = item.withBaseline["power/energy-cores/"]
          }
          if (
            item.withBaseline?.["power/energy-pkg/"] !== null &&
            item.withBaseline?.["power/energy-pkg/"] !== undefined
          ) {
            transformed.pkgWithBaseline = item.withBaseline["power/energy-pkg/"]
          }
          if (
            item.withoutBaseline?.["power/energy-cores/"] !== null &&
            item.withoutBaseline?.["power/energy-cores/"] !== undefined
          ) {
            transformed.coresWithoutBaseline = item.withoutBaseline["power/energy-cores/"]
          }
          if (
            item.withoutBaseline?.["power/energy-pkg/"] !== null &&
            item.withoutBaseline?.["power/energy-pkg/"] !== undefined
          ) {
            transformed.pkgWithoutBaseline = item.withoutBaseline["power/energy-pkg/"]
          }
          return transformed
        })
        .sort((a, b) => new Date(a.created_at).getTime() - new Date(b.created_at).getTime()) // Sort by date

      setData(transformedData)
    } catch (err) {
      setError(err instanceof Error ? err.message : "An unknown error occurred")
    } finally {
      setLoading(false)
    }
  }, [])

  useEffect(() => {
    if (repo && branch) {
      fetchConsumptionData({ repo, branch })
    }
  }, [repo, branch, fetchConsumptionData])

  return (
    <div className="flex flex-col min-h-screen bg-gray-50 p-6">
      <header className="bg-white border-b border-gray-200 px-6 py-4 mb-6 rounded-lg shadow-sm">
        <h1 className="text-2xl font-semibold text-gray-900">Historical Consumption Dashboard</h1>
      </header>

      <main className="flex-1 max-w-7xl mx-auto w-full">
        {!repo || !branch ? (
          <Card className="border-blue-200 bg-blue-50">
            <CardContent className="pt-6 flex items-center justify-center gap-2">
              <AlertCircle className="w-5 h-5 text-blue-600" />
              <p className="text-blue-800">
                Please provide `repo` and `branch` query parameters in the URL.
                <br />
                Example:{" "}
                <code className="text-sm bg-blue-100 px-2 py-1 rounded">/consumption?repo=my-repo&branch=main</code>
              </p>
            </CardContent>
          </Card>
        ) : loading ? (
          <Card>
            <CardContent className="pt-6 flex flex-col items-center justify-center gap-4">
              <Loader2 className="w-8 h-8 animate-spin text-blue-500" />
              <p className="text-center text-gray-600">
                Loading historical consumption data for {repo}/{branch}...
              </p>
            </CardContent>
          </Card>
        ) : error ? (
          <Card className="border-red-200 bg-red-50">
            <CardContent className="pt-6 flex items-center justify-center gap-2">
              <AlertCircle className="w-5 h-5 text-red-600" />
              <p className="text-red-600">Error: {error}</p>
            </CardContent>
          </Card>
        ) : (
          <ConsumptionChart data={data} repo={repo} branch={branch} />
        )}
      </main>
    </div>
  )
}
