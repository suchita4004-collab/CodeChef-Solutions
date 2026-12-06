
N = int(input())

if N <= 1:
    print("Not Prime")
else:
    prime = True
    i = 2

    while i * i <= N:
        if N % i == 0:
            prime = False
            break
        i += 1

    if prime:
        print("Prime")
    if not prime:
        print("Not Prime")
