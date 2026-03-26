"""
Python Program for Odd Numbers
Covers:
  1. Check if a number is odd
  2. Print odd numbers in a range
  3. Find odd numbers in a list
  4. Sum of odd numbers in a range
  5. First N odd numbers
"""

# ─────────────────────────────────────────────
# 1. Check if a single number is odd
# ─────────────────────────────────────────────
def is_odd(n: int) -> bool:
    """Return True if n is an odd number."""
    return n % 2 != 0


# ─────────────────────────────────────────────
# 2. Print all odd numbers in a given range
# ─────────────────────────────────────────────
def odd_numbers_in_range(start: int, end: int) -> list:
    """Return a list of odd numbers between start and end (inclusive)."""
    return [n for n in range(start, end + 1) if n % 2 != 0]


# ─────────────────────────────────────────────
# 3. Filter odd numbers from a list
# ─────────────────────────────────────────────
def filter_odd(numbers: list) -> list:
    """Return only the odd numbers from a given list."""
    return list(filter(lambda x: x % 2 != 0, numbers))


# ─────────────────────────────────────────────
# 4. Sum of odd numbers in a range
# ─────────────────────────────────────────────
def sum_of_odds(start: int, end: int) -> int:
    """Return the sum of all odd numbers between start and end (inclusive)."""
    return sum(n for n in range(start, end + 1) if n % 2 != 0)


# ─────────────────────────────────────────────
# 5. First N odd numbers
# ─────────────────────────────────────────────
def first_n_odds(n: int) -> list:
    """Return the first n odd numbers starting from 1."""
    return [2 * i + 1 for i in range(n)]


# ─────────────────────────────────────────────
# Main – demonstrate all functions
# ─────────────────────────────────────────────
if __name__ == "__main__":

    # 1. Check if a number is odd
    print("=" * 45)
    print("1. Check if a number is odd")
    print("=" * 45)
    for num in [1, 4, 7, 10, 13]:
        print(f"   {num} is {'odd' if is_odd(num) else 'even'}")

    # 2. Odd numbers in a range
    print("\n" + "=" * 45)
    print("2. Odd numbers from 1 to 20")
    print("=" * 45)
    odds = odd_numbers_in_range(1, 20)
    print(f"   {odds}")

    # 3. Filter odd numbers from a list
    print("\n" + "=" * 45)
    print("3. Filter odd numbers from a list")
    print("=" * 45)
    sample = [3, 8, 15, 22, 37, 44, 51]
    print(f"   Input  : {sample}")
    print(f"   Odds   : {filter_odd(sample)}")

    # 4. Sum of odd numbers
    print("\n" + "=" * 45)
    print("4. Sum of odd numbers from 1 to 100")
    print("=" * 45)
    total = sum_of_odds(1, 100)
    print(f"   Sum = {total}")

    # 5. First N odd numbers
    print("\n" + "=" * 45)
    print("5. First 10 odd numbers")
    print("=" * 45)
    print(f"   {first_n_odds(10)}")
    print("=" * 45)
