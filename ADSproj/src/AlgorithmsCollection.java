import java.util.Scanner;

public class AlgorithmsCollection {

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);

        System.out.println("Choose task:");
        System.out.println("1 - Check Anagram");
        System.out.println("2 - Find Kth Smallest");
        System.out.println("3 - Find Median");
        System.out.println("4 - Calculate Shipping Capacity");

        int selectedTask = inputReader.nextInt();

        if (selectedTask == 1) {
            inputReader.nextLine();
            String firstWord = inputReader.nextLine();
            String secondWord = inputReader.nextLine();
            checkIfStringsAreAnagrams(firstWord, secondWord);

        } else if (selectedTask == 2) {
            int size = inputReader.nextInt();
            int[] numbers = readIntegerArray(inputReader, size);
            int kPosition = inputReader.nextInt();

            findKthSmallestElement(numbers, kPosition);

        } else if (selectedTask == 3) {
            int size = inputReader.nextInt();
            int[] numbers = readIntegerArray(inputReader, size);

            findMedianValue(numbers);

        } else if (selectedTask == 4) {
            int size = inputReader.nextInt();
            int[] weights = readIntegerArray(inputReader, size);
            int days = inputReader.nextInt();

            calculateMinimumShippingCapacity(weights, days);
        }
    }


    public static void checkIfStringsAreAnagrams(String firstWord, String secondWord) {
        char[] firstChars = firstWord.toCharArray();
        char[] secondChars = secondWord.toCharArray();

        sortCharacterArray(firstChars, 0, firstChars.length - 1);
        sortCharacterArray(secondChars, 0, secondChars.length - 1);

        if (areCharacterArraysEqual(firstChars, secondChars)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static void findKthSmallestElement(int[] numbers, int kPosition) {
        sortIntegerArray(numbers, 0, numbers.length - 1);
        System.out.println(numbers[kPosition - 1]);
    }


    public static void findMedianValue(int[] numbers) {
        sortIntegerArray(numbers, 0, numbers.length - 1);
        System.out.println(numbers[numbers.length / 2]);
    }


    public static void calculateMinimumShippingCapacity(int[] weights, int days) {
        int result = findMinimumCapacity(weights, days);
        System.out.println(result);
    }

    public static int findMinimumCapacity(int[] weights, int days) {
        int left = findMaximumWeight(weights);
        int right = findTotalWeight(weights);

        while (left < right) {
            int middle = (left + right) / 2;

            if (canShipWithinDays(weights, days, middle)) {
                right = middle;
            } else {
                left = middle + 1;
            }
        }

        return left;
    }

    public static boolean canShipWithinDays(int[] weights, int days, int capacity) {
        int requiredDays = 1;
        int currentLoad = 0;

        for (int weight : weights) {
            if (currentLoad + weight > capacity) {
                requiredDays++;
                currentLoad = 0;
            }
            currentLoad += weight;
        }

        return requiredDays <= days;
    }

    public static int findMaximumWeight(int[] weights) {
        int max = weights[0];
        for (int weight : weights) {
            if (weight > max) max = weight;
        }
        return max;
    }

    public static int findTotalWeight(int[] weights) {
        int sum = 0;
        for (int weight : weights) sum += weight;
        return sum;
    }

    public static void sortIntegerArray(int[] numbers, int left, int right) {
        if (left < right) {
            int middle = (left + right) / 2;

            sortIntegerArray(numbers, left, middle);
            sortIntegerArray(numbers, middle + 1, right);

            mergeIntegerArrays(numbers, left, middle, right);
        }
    }

    public static void mergeIntegerArrays(int[] numbers, int left, int middle, int right) {
        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        int[] leftPart = new int[leftSize];
        int[] rightPart = new int[rightSize];

        for (int i = 0; i < leftSize; i++)
            leftPart[i] = numbers[left + i];

        for (int j = 0; j < rightSize; j++)
            rightPart[j] = numbers[middle + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < leftSize && j < rightSize) {
            if (leftPart[i] <= rightPart[j]) {
                numbers[k++] = leftPart[i++];
            } else {
                numbers[k++] = rightPart[j++];
            }
        }

        while (i < leftSize) numbers[k++] = leftPart[i++];
        while (j < rightSize) numbers[k++] = rightPart[j++];
    }

    public static void sortCharacterArray(char[] characters, int left, int right) {
        if (left < right) {
            int middle = (left + right) / 2;

            sortCharacterArray(characters, left, middle);
            sortCharacterArray(characters, middle + 1, right);

            mergeCharacterArrays(characters, left, middle, right);
        }
    }

    public static void mergeCharacterArrays(char[] characters, int left, int middle, int right) {
        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        char[] leftPart = new char[leftSize];
        char[] rightPart = new char[rightSize];

        for (int i = 0; i < leftSize; i++)
            leftPart[i] = characters[left + i];

        for (int j = 0; j < rightSize; j++)
            rightPart[j] = characters[middle + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < leftSize && j < rightSize) {
            if (leftPart[i] <= rightPart[j]) {
                characters[k++] = leftPart[i++];
            } else {
                characters[k++] = rightPart[j++];
            }
        }

        while (i < leftSize) characters[k++] = leftPart[i++];
        while (j < rightSize) characters[k++] = rightPart[j++];
    }

    public static boolean areCharacterArraysEqual(char[] first, char[] second) {
        if (first.length != second.length) return false;

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) return false;
        }
        return true;
    }

    public static int[] readIntegerArray(Scanner inputReader, int size) {
        int[] numbers = new int[size];
        for (int index = 0; index < size; index++) {
            numbers[index] = inputReader.nextInt();
        }
        return numbers;
    }
}