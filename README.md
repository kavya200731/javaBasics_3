# JavaBasics3 - Basic Java Programming Practice

This project contains the independent Core Java solutions for every program listed in the seven sections of the assignment. Each source file has its own public class and `main` method, and reads any required values from `Scanner`.

> **Question-count note:** The request calls these “65 programs,” but its supplied folder structure lists 60 Java files (10 + 10 + 5 + 10 + 10 + 5 + 10). All 60 listed programs are included; no additional five questions were specified.

## Sections and programs

### Section 1 - Basic Input, Output & Operators

1. `Q01_WorkingHours.java` - Working hours including overnight shifts
2. `Q02_FuelCost.java` - Journey fuel cost
3. `Q03_RestaurantBill.java` - Equal restaurant bill split
4. `Q04_TotalSeconds.java` - Days, hours, and minutes to seconds
5. `Q05_RemainingBalance.java` - Balance after product purchases
6. `Q06_PriceIncrease.java` - Percentage price change
7. `Q07_DataConsumption.java` - MB and KB to GB (base 1024)
8. `Q08_AttendancePercentage.java` - Attendance percentage
9. `Q09_SimpleInterest.java` - Simple interest and final balance
10. `Q10_CurrencyNotes.java` - Minimum notes for the supplied denominations

### Section 2 - Conditional Statements

1. `Q01_ValidDate.java` - Date validation including leap years
2. `Q02_DivisibleBy3Or7.java` - Divisibility by 3 and/or 7
3. `Q03_ShippingCharge.java` - Parcel shipping charge
4. `Q04_VotingEligibility.java` - Voting and election eligibility
5. `Q05_MobileRecharge.java` - Recharge price plus entered tax
6. `Q06_QuadraticRoots.java` - Quadratic root type and values
7. `Q07_ValidTime.java` - 24-hour time validation
8. `Q08_TriangleAngles.java` - Triangle validity and angle type
9. `Q09_OvertimePayment.java` - Overtime beyond 40 hours at 150 per hour
10. `Q10_MultipleOf4Or6.java` - Divisibility by exactly one of 4 and 6

### Section 3 - Switch Statements

1. `Q01_AreaCalculator.java` - Square, circle, rectangle, or trapezium area
2. `Q02_TrafficSignal.java` - Traffic signal action
3. `Q03_StudentResult.java` - Total, average, or grade
4. `Q04_FoodOrdering.java` - Food item and quantity bill
5. `Q05_WeekdayName.java` - Day number to weekday (Monday = 1)

### Section 4 - Looping Statements

1. `Q01_DescendingTable.java` - Descending multiplication table
2. `Q02_AlternateSum.java` - Sum of 1, 3, 5, ... up to N
3. `Q03_ExactlyThreeFactors.java` - Values with exactly three factors
4. `Q04_FactorialTrailingZeros.java` - Factorial trailing zeros without computing factorial
5. `Q05_NumberSeries.java` - Series `2, 6, 12, 20, ...`
6. `Q06_TwoDigitCombinations.java` - Two-digit combinations of 1, 2, and 3
7. `Q07_DigitalRoot.java` - Repeated digit sum
8. `Q08_SquareSeriesSum.java` - Sum of the first N squares
9. `Q09_ATMPinVerification.java` - PIN verification with three attempts (PIN: 1234)
10. `Q10_NumberToWords.java` - Digits in words without converting the input to a string

### Section 5 - Number-Based Programs

1. `Q01_KaprekarNumber.java` - Kaprekar number check
2. `Q02_SmithNumber.java` - Smith number check
3. `Q03_DisariumNumber.java` - Disarium number check
4. `Q04_KeithNumber.java` - Keith number check
5. `Q05_PronicNumber.java` - Pronic number check
6. `Q06_LargestPrimeDigit.java` - Largest prime digit
7. `Q07_SumOfPrimeFactors.java` - Sum of prime factors, including repeats
8. `Q08_CircularPrime.java` - Circular prime check
9. `Q09_FactorPairs.java` - Positive factor pairs
10. `Q10_NextPalindrome.java` - Next larger palindrome

### Section 6 - Pattern Programs

1. `Q46_NumberPattern.java` - Consecutive-number triangle
2. `Q47_AlphabetPattern.java` - Increasing and decreasing alphabet rows
3. `Q48_PyramidNumberPattern.java` - Centered palindromic number pyramid
4. `Q49_StarPattern.java` - Converging double-star pattern
5. `Q50_BinaryPattern.java` - Alternating binary rows

### Section 7 - Basic Array Programs

1. `Q01_LongestIncreasingSequence.java` - Longest contiguous increasing sequence
2. `Q02_OddOccurrence.java` - Odd-occurring value using XOR
3. `Q03_AlternatePositiveNegative.java` - Alternating positive and negative values
4. `Q04_EquilibriumIndex.java` - Equilibrium indices (0-based)
5. `Q05_LeadersInArray.java` - Leaders from left to right
6. `Q06_MajorityElement.java` - Verified majority element
7. `Q07_SmallestMissingPositive.java` - Smallest missing positive integer
8. `Q08_EvenOddIndexArrangement.java` - Even-index values smaller than odd-index values
9. `Q09_KadaneAlgorithm.java` - Maximum contiguous subarray sum
10. `Q10_LongestSubarrayTargetSum.java` - Longest subarray matching a target sum

## Compile and run in VS Code (Windows PowerShell)

Open the VS Code terminal in the workspace folder that contains `JavaBasics3`.
The interactive menu runner compiles the chosen source file and leaves the terminal
available for keyboard input:

```powershell
.\JavaBasics3\run.ps1
```

If PowerShell blocks the script in the current terminal session, run it with:

```powershell
powershell -ExecutionPolicy Bypass -File .\JavaBasics3\run.ps1
```

Compile all 60 programs into separate output directories by section. Separate
directories are needed because the same question class names (such as `Q01`)
are reused across sections:

```powershell
$sections = Get-ChildItem .\JavaBasics3 -Directory -Filter 'Section*'
foreach ($section in $sections) {
    $output = Join-Path .\JavaBasics3\out $section.Name
    New-Item -ItemType Directory -Force $output | Out-Null
    $sources = Get-ChildItem $section.FullName -Filter *.java | ForEach-Object { $_.FullName }
    javac -Xlint:all -Werror -d $output $sources
    if ($LASTEXITCODE -ne 0) { throw "Compilation failed in $($section.Name)" }
}
```

Run a compiled class using its section output directory:

```powershell
java -cp .\JavaBasics3\out\Section1_BasicInputOutput Q01_WorkingHours
java -cp .\JavaBasics3\out\Section2_ConditionalStatements Q01_ValidDate
```

To compile and run one file from its section folder in the integrated terminal:

```powershell
Set-Location .\JavaBasics3\Section1_BasicInputOutput
javac Q01_WorkingHours.java
java Q01_WorkingHours
```

All programs read input from the terminal when prompted. The workspace currently
contains 60 Java files in the requested folders; five additional source files
were not present in the supplied project.

The mobile recharge program asks for the plan price and tax rate because the assignment does not provide fixed values. The overtime rate is stated in its program as 150 per hour.
# javaBasics_3
