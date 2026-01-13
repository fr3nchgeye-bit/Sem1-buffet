num = int(input("enter a number: "))
vertorhoriz = input("would you like the line vertical or horizontal: ")
print()

if vertorhoriz == "vertical":
    for x in range(0,num):
        print("*")
        
if vertorhoriz == "horizontal":
    for x in range(0,num):
        print("*", end="" )