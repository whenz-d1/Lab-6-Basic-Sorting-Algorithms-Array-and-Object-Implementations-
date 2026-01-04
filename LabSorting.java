package labsorting;

public class LabSorting {

    // ---------------- Helper Methods ----------------
    // Print integer array
    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }

    // Print Student array
    public static void printStudents(Student[] students) {
        for (Student s : students) System.out.print(s + " ");
        System.out.println();
    }

    // ---------------- Task 1: Array-Based Sorting ----------------
    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        System.out.print("Before Bubble Sort: ");
        printArray(arr);

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.print("After Bubble Sort: ");
        printArray(arr);
        System.out.println();
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        System.out.print("Before Selection Sort: ");
        printArray(arr);

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        System.out.print("After Selection Sort: ");
        printArray(arr);
        System.out.println();
    }

    // Insertion Sort
    public static void insertionSort(int[] arr) {
        System.out.print("Before Insertion Sort: ");
        printArray(arr);

        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        System.out.print("After Insertion Sort: ");
        printArray(arr);
        System.out.println();
    }

    // ---------------- Task 2: Object-Based Sorting ----------------
    // Bubble Sort by Grade
    public static void bubbleSortByGrade(Student[] students) {
        System.out.print("Before Grade Sort: ");
        printStudents(students);

        int n = students.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (students[j].grade > students[j + 1].grade) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        System.out.print("After Grade Sort: ");
        printStudents(students);
        System.out.println();
    }

    // Bubble Sort by Name
    public static void bubbleSortByName(Student[] students) {
        System.out.print("Before Name Sort: ");
        printStudents(students);

        int n = students.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (students[j].name.compareTo(students[j + 1].name) > 0) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        System.out.print("After Name Sort: ");
        printStudents(students);
        System.out.println();
    }

    // ---------------- Main Method ----------------
    public static void main(String[] args) {

        // --- Task 1: Array-Based Sorting ---
        System.out.println("=== Task 1: Array Sorting ===");
        int[] numbers = {7, 3, 9, 2, 5};
        bubbleSort(numbers.clone());
        selectionSort(numbers.clone());
        insertionSort(numbers.clone());

        // --- Task 2: Student Sorting ---
        System.out.println("=== Task 2: Student Sorting ===");
        Student[] students = {
            new Student("Alice", 85),
            new Student("Bob", 75),
            new Student("Charlie", 90)
        };
        bubbleSortByGrade(students.clone());
        bubbleSortByName(students.clone());

        // --- Task 3: Manual Tracing ---
        System.out.println("=== Task 3: Manual Tracing ===");
        System.out.println("Manually trace the steps of each sort for array [7, 3, 9, 2, 5] on paper or in comments.");
        System.out.println("Count total comparisons for each algorithm.");
        System.out.println("Challenge: Explain why comparison-based sorting cannot go below O(n log n).");
    }
}

// ---------------- Student Class ----------------
class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return name + "(" + grade + ")";
    }
}
