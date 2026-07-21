def get_day_value(day):
    days = {
        "sun": 0,
        "mon": 1,
        "tue": 2,
        "wed": 3,
        "thu": 4,
        "fri": 5,
        "sat": 6
    }
    return days.get(day, -1)


start = input("Enter starting day: ")
n = int(input("Enter number of days: "))

day = get_day_value(start)

# Days until first Sunday
days_to_sunday = (7 - day) % 7

count = 0

if days_to_sunday < n:
    count = 1 + (n - days_to_sunday - 1) // 7

print("Number of Sundays =", count)