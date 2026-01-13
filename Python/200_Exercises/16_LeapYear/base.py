year = input("Enter a year and I will see if it is a leap year: ")

if int(year)%4 != 0:
    print(year + " is not a a leap year")
 
if int(year)%400 == 0:
    print(year + " is a leap year")
    
elif int(year)%100 == 0:
    print(year + " is not a leap year")
    

elif int(year)%4 == 0:
    print(year + " is a leap year")
    


