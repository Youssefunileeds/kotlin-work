
// COMP2850 Portfolio: Week 3
// Function for calculating the median

// to calculate the median of a list of numbers
fun median(numbers: List<Float>): Float {
    // to be able to check if the list is empty
    if (numbers.isEmpty()) {
        throw IllegalArgumentException("The list is empty")
    }
    // to sort the numbers from smallest to largest
    val sortedNumbers = numbers.sorted()
    // to find the middle position
    val middle = sortedNumbers.size / 2
    // to check if the list has an odd or even number of elements
    if (sortedNumbers.size % 2 == 1) {
        // to return the middle number
        return sortedNumbers[middle]
    } else {
        // to calculate the average of the two middle numbers
        return (sortedNumbers[middle - 1] + sortedNumbers[middle]) / 2
    }
}
