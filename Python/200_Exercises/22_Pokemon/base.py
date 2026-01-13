import requests
import random

poke = input("choose your pokemon: ")
pokemon = requests.get("https://pokeapi.co/api/v2/pokemon/" + poke).json()

# Use this JSON formatter to better visualize the JSON from the Pokemon website
# https://jsonformatter.org/json-viewer


print("Name:")
print("   " + pokemon["name"])

print("Height:")
print("   " + str(pokemon["height"]) + " m")

print("Weight:")
print("   " + str(pokemon["weight"]) + " kg")

print("Abilities: ")
print("   " + pokemon["abilities"][0]["ability"]["name"])
print("   " + pokemon["abilities"][1]["ability"]["name"])