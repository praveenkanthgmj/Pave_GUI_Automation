import os
import sys
from flask import Flask, request, jsonify
from flask_restx import Api, Resource, fields
sys.path.append(os.path.abspath(os.path.join(os.path.dirname(__file__), "..")))
from dcls import *
import importlib

PORT = int(os.environ.get("PORT", 5000))
app = Flask(__name__)
api = Api(app, version="1.0", title="REST2REST API", description="Generated REST2REST API")

ns = api.namespace("rest", description="REST2REST operations")
adduser_model = ns.model("addUserReq", {})
adduser_response = ns.model("addUserRes", {"message": fields.String})
@ns.route("/user/adduser")
class addUser(Resource):
    @ns.expect(adduser_model)
    @ns.marshal_with(adduser_response)
    def post(self):
        """Handle POST /user/adduser"""
        return {"message": "Handled POST /user/adduser"}

getuser_model = ns.model("GetUserReq", {})
getuser_response = ns.model("GetUserRes", {"message": fields.String})
@ns.route("/user/getuser")
class GetUser(Resource):
    @ns.marshal_with(getuser_response)
    def get(self):
        """Handle GET /user/getuser"""
        return {"message": "Handled GET /user/getuser"}

api.add_namespace(ns, path="/rest")

if __name__ == "__main__":
    app.run(debug=True, port=PORT)