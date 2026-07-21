# Binary Representation (Toggle all bits)

n = int(input("Enter the value of N: "))

binary = ""

# Convert decimal to binary
while n > 0:
    temp = n & 1
    binary = str(temp) + binary
    n = n >> 1

power = 0
result = 0

# Toggle bits and convert back to decimal
for i in range(len(binary) - 1, -1, -1):
    if binary[i] == '0':
        result += 2 ** power
    power += 1

print("Result:", result)