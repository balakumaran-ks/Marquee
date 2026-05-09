'''
given a number n , count all digit occurences from 1 to n
'''

def countAllDigits(n: int) -> list:
    # Handle edge case
    if n <= 0:
        return [0] * 10
    
    # Initialize counts for digits 0-9
    counts = [0] * 10
    i = 1  # Position multiplier (1, 10, 100, ...)

    # Process each digit position
    while i <= n:
        # Calculate divider and parts
        divider = i * 10
        before = n // divider  # Higher digits
        current = (n // i) % 10  # Current digit
        after = n % i  # Lower digits
        
        # Count each digit (0-9) at this position
        for digit in range(10):
            if digit == 0:
                # Skip leading zeros: count only when before > 0
                counts[digit] += before * i
            else:
                # Add occurrences from before
                counts[digit] += before * i
                # Add occurrences from current position
                if current == digit:
                    counts[digit] += after + 1  # Full range up to after
                elif current > digit:
                    counts[digit] += i  # Full position count
        
        # Move to next position
        i *= 10
    
    # Return counts as a list
    return counts

print(countAllDigits(100))
print(countAllDigits(200))
print(countAllDigits(300))
print(countAllDigits(400))
print(countAllDigits(500))
print(countAllDigits(600))
print(countAllDigits(700))
print(countAllDigits(800))
print(countAllDigits(900))
print(countAllDigits(1000))