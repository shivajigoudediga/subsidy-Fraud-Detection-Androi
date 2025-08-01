from fastapi import FastAPI, UploadFile, File, Form
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import JSONResponse
from utils.predictor import predict_fraud
import shutil
import os

app = FastAPI()

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_methods=["*"],
    allow_headers=["*"],
)

UPLOAD_FOLDER = "uploads"
os.makedirs(UPLOAD_FOLDER, exist_ok=True)

@app.post("/predict/")
async def predict(
    aadharImage: UploadFile = File(...),
    selfieImage: UploadFile = File(...),
    latitude: str = Form(...),
    longitude: str = Form(...)
):
    try:
        aadhaar_path = os.path.join(UPLOAD_FOLDER, aadharImage.filename)
        selfie_path = os.path.join(UPLOAD_FOLDER, selfieImage.filename)

        with open(aadhaar_path, "wb") as buffer:
            shutil.copyfileobj(aadharImage.file, buffer)

        with open(selfie_path, "wb") as buffer:
            shutil.copyfileobj(selfieImage.file, buffer)

        result = predict_fraud(aadhaar_path, selfie_path, latitude, longitude)
        return JSONResponse(content={"prediction": result})
    except Exception as e:
        return JSONResponse(content={"error": str(e)}, status_code=500)
