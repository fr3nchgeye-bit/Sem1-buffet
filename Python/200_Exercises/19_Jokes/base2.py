import requests
joke = requests.get("https://v2.jokeapi.dev/joke/Any?blacklistFlags=nsfw,religious,political,racist,sexist,explicit&type=twopart").json()
# joke = requests.get("https://v2.jokeapi.dev/joke/Any?blacklistFlags=nsfw,religious,political,racist,sexist,explicit&type=twopart").json()


# Jokes with 2 parts have a set up and delivery
# joke["setup"] -> References the String of the setup of the joke
# joke["delivery"] -> References the String of the delivery part of the joke

e = int(input("How many jokes do you want? "))
count = 1

for f in range(0,e):
    joke = requests.get("https://v2.jokeapi.dev/joke/Any?blacklist=nsfw,religious,political,sexist,explicit&type=twopart").json()
    
    print(str(count) + ":")
    print(joke["setup"])
    print(joke["delivery"])
    print()
    count = count + 1
    