#-------------Methods-------------
# This method should return the largest of 3 integers
def lot(x, y, z):
   if x > y and x > z:
       return x
   elif y > x and y > z:
       return y
   else:
       return z

# This method should combine all the words in the list into a sentence with spaces between
def formSentence(wordList):
    oo = 0
    for bloop in wordList:
        print(words[oo], end=" ")
        oo = oo + 1

# This method should combine all the words in the list in reverse into a sentence with spaces between
#def reverseSentence(wordList):
    # Code here

#--------------Code--------------
x = int(input("Enter a number: "))
y = int(input("Enter another number: "))
z = int(input("Enter another number: "))

lot = [a, b, c]
ans = lot

print("The largest of the three numbers is " + str(ans))
print()

words = ["This", "will", "become", "the", "coolest", "sentence", "yahoo"]
sentence = formSentence(words)
print(sentence)

print()
print("The same sentence backwards!")
sentence = reverseSentence(words)
print(sentence)