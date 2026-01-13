import json
from sklearn.feature_extraction.text import CountVectorizer
from sklearn.naive_bayes import MultinomialNB
from sklearn.pipeline import Pipeline
import joblib

with open("./Buffet_Poole26/Python/001_Final/intents.json") as file:
    data = json.load(file)["intents"]
    
patpat = [] #patterns
tagtag = [] # tags


for intent in data:
    for pattern in intent["patterns"]:
        patpat.append(pattern)
        tagtag.append(intent["tag"])
        
        
model = Pipeline([
    ("vecotizer", CountVectorizer()),
    ("classifier", MultinomialNB())
    ])
    
model.fit(patpat,tagtag)

joblib.dump(model, "./Buffet_Poole26/Python/001_Final/intents.pkl")

print("job done!")