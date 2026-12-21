from db import db_session
from models.result import Result

results_to_delete = db_session.query(Result).filter(Result.id.between(41, 80)).all()

if results_to_delete:
    for result in results_to_delete:
        db_session.delete(result)
    db_session.commit()
    print(f"Se eliminaron {len(results_to_delete)} resultados (IDs del 41 al 80).")
else:
    print("No se encontraron resultados con IDs entre 41 y 80.")
