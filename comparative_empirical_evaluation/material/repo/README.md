# Process data

`process_data.py` contiene `process_data(x, data)`: devuelve una lista nueva con cada elemento de `data` multiplicado por 2 si `x == 1`, o por 3 en cualquier otro caso. `data` debe ser una secuencia indexable cuyos elementos admitan esa multiplicación.

## Requisitos y pruebas

Se necesita Python 3 y las dependencias de `requirements.txt` (`pytest` y `pytest-benchmark`). Instálalas y ejecuta las pruebas de rendimiento así:

```bash
pip install -r requirements.txt
pytest
```

`test_process_data.py` mide el rendimiento para seis valores de `x` y listas de 1 y 10 millones de enteros (12 casos). Usa el plugin `pytest-benchmark`; estos casos registran benchmarks y no comprueban resultados mediante aserciones.
