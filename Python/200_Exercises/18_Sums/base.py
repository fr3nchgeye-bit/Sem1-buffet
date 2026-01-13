num = int(input("Please enter a number: "))

a = 1
total = 0

print()

for x in range(0,num):
    
    total = a + total 
    
    print(a, end=(" + "))
  
    a = a + 1

print()
print("the sum of 1 and " + str(num) + " is: " + str(total))
