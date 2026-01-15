# age=input("enter a number: ")
# if int(age)>=18 and int(age)<50:
#     print("you are adult")  #indentation
#     print("you can vote")

# elif int(age)<18 and int(age)>3:
#      print("You are in school")
# else:
#      print("you can not vote")

# print("Thank You!")    
first=input("Enter your first number:")
operator=input("Enter any operator( +,-,/,*,% ): ")
second=input("Enter the second number: ")
if operator=="+":
   print(int(first)+int(second))
elif operator=="-":
   print(int(first)-int(second))
elif operator=="/":
   print(int(first)/int(second))
elif operator=="*":
   print(int(first)*int(second))
elif operator=="%":
   print(int(first)%int(second))
else: print("invalid operation: ")
print("thank you")