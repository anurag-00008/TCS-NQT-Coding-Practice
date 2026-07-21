import math
n=int(input("Enter a number:"))
if n==0:
    print(1)
else:
    msb=int(math.log2(n))
    mask = (1 << (msb + 1)) - 1
    result=n^mask
    print("Result:",result)  