n = int(input())
arr = list(map(int, input().split()))

minimum = arr[0]

for i in range(1, n):
    if arr[i] < minimum:
        minimum = arr[i]

print(minimum)