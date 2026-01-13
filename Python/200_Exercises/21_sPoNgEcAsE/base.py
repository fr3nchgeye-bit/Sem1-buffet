str = input()

str = str.upper()

count = 1

print()

for char in str:
    if count%2 == 0:
        print(char.lower(), end =(""))
    else:
        print(char.upper(), end=(""))
        
    count = count+1

