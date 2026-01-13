# Type "pip install sklearn" into the terminal
import json
import random
import joblib
from datetime import datetime
import requests

model = joblib.load("./Buffet_Poole26/Python/001_Final/intents.pkl")


with open("./Buffet_Poole26/Python/001_Final/intents.json") as file:
    data = json.load(file)["intents"]
    
def get_response(tag):
    responses = []
    for intent in data:
        if intent["tag"] == tag:
            responses = intent
            break
    response = random.choice(responses["responses"])
    return response
    
print("SANT-AI 3000, the jolly christmas clanker")
print()

while True:
    intup = input("You: ")
    print()
    
    if intup.lower() == "exit":
        print("goodbye!")
        break
    
    prediction = model.predict([intup])[0]
    response = get_response(prediction)
    print("SANT-AI: " + response)