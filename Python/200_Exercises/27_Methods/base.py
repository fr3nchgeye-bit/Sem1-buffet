
def add(x, y):
    sum = x + y
    return sum
    
#----------------------------
ans = add(8, 3)

print(ans)
def mult(x, y):
    prodo = x * y
    return prodo
    
#----------------------------
print()
ans = mult(6, 7)

print(ans)
#----------------------------
print()

oo = ["xbox", "fireworks", "saquoia tree", "hermit crab", "corn"]


def printList(oo):
    i = 1
    for item in oo:
        print(str(i) + ". " + item)
        i = i + 1

printList(oo)
#----------------------------
print()
print()

numbo = ["67","89","43","54","65","3","33","3333","27","200","0"]


def addList(numbo):
    sum = 0
    for num in numbo:
        sum = sum + int(num)
        
    return sum
    
print(addList(numbo))
