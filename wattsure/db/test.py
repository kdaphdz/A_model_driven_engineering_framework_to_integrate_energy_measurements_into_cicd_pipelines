from db import db_session
from models.result import Result

results = db_session.query(Result).all()

print(results)

db_session.close()
