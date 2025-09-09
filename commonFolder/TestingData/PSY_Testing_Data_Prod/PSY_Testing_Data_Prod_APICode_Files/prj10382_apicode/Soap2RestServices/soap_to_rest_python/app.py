from flask import Flask, request, jsonify
from flask_restx import Api, Resource, fields
import os
import sys
from config import PORT
sys.path.append(os.path.dirname(os.path.abspath(__file__)))
from dcls import *
app = Flask(__name__)
api = Api(app, version="1.0", title="API", description="Generated API")

from services.phsusnapsoapservice import phsusnapsoapservice_ns
api.add_namespace(phsusnapsoapservice_ns, path="/api/phsusnapsoapservice")

if __name__ == "__main__":
    app.run(debug=True, port=PORT)