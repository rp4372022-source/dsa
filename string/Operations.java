package string;

public class Operations {
    public static void main(String[] args) {
        
// 1. String Methods (Immutable)

// Since String objects cannot be changed once created, every method that modifies a string returns a new String object.

// Inspection & Length

// • length() – Returns the number of characters in the string.
// • isEmpty() – Returns true if length is 0.
// • isBlank() – (Java 11+) Returns true if the string is empty or contains only whitespace.
// • charAt(int index) – Returns the char value at the specified index.
// • chars() / codePoints() – Returns an IntStream of character/code point values.

// Comparison

// • equals(Object obj) – Compares exact string content (case-sensitive).
// • equalsIgnoreCase(String str) – Compares string content ignoring uppercase/lowercase.
// • compareTo(String str) – Compares two strings lexicographically (alphabetically).
// • compareToIgnoreCase(String str) – Lexicographical comparison ignoring case.
// • contentEquals(CharSequence cs) – Compares a String with a StringBuffer or StringBuilder.

// Searching & Checking

// • contains(CharSequence s) – Returns true if the string contains the specified sequence.
// • startsWith(String prefix) – Checks if the string starts with the given prefix.
// • endsWith(String suffix) – Checks if the string ends with the given suffix.
// • indexOf(String str) – Returns the index of the first occurrence of str (or -1 if not found).
// • lastIndexOf(String str) – Returns the index of the last occurrence of str.
// • matches(String regex) – Checks if the string matches a regular expression.

// Extraction & Slicing

// • substring(int beginIndex) – Returns a new string from beginIndex to the end.
// • substring(int beginIndex, int endIndex) – Returns a substring from beginIndex to endIndex - 1.
// • split(String regex) – Splits the string around matches of the given regex into a String[].
// • toCharArray() – Converts the string into a new char[].

// Modification & Formatting (Returns a new String)

// • concat(String str) – Appends str to the end of the string.
// • replace(char oldChar, char newChar) – Replaces all occurrences of oldChar with newChar.
// • replace(CharSequence target, CharSequence replacement) – Replaces all literal target sequences.
// • replaceAll(String regex, String replacement) – Replaces every substring matching the regex.
// • replaceFirst(String regex, String replacement) – Replaces only the first regex match.
// • toLowerCase() / toUpperCase() – Converts all characters to lower or upper case.
// • trim() – Removes leading and trailing ASCII whitespace (<= U+0020).
// • strip() – (Java 11+) Removes all leading and trailing Unicode whitespace (preferred over trim()).
// • stripLeading() / stripTrailing() – (Java 11+) Strips whitespace from the start or end only.
// • repeat(int count) – (Java 11+) Repeats the string count times.
// • indent(int n) – (Java 12+) Adjusts indentation of each line.

// Static Helper Methods (Called on String.methodName(...))

// • String.valueOf(data) – Converts primitives (int, boolean, double), char[], or objects into a String.
// • String.join(CharSequence delimiter, elements...) – Joins multiple strings together with a delimiter.
// • String.format(String format, Object... args) – Returns a formatted string using format specifiers (%s, %d, etc.).

// 2. StringBuilder & StringBuffer Methods (Mutable)

// Both StringBuilder and StringBuffer have the exact same set of methods and modify the character sequence in-place without creating new objects.

// Core Modification Methods

// • append(data) – Adds data (String, int, char, boolean, Object, etc.) to the end of the sequence.
// • insert(int offset, data) – Inserts data at the specified index position.
// • delete(int start, int end) – Removes characters from start to end - 1.
// • deleteCharAt(int index) – Removes the single character at index.
// • replace(int start, int end, String str) – Replaces characters from start to end - 1 with str.
// • reverse() – Reverses the entire character sequence in-place.
// • setCharAt(int index, char ch) – Overwrites the character at index with ch.

// Capacity & Memory Management

// • capacity() – Returns the current allocated storage capacity (default is 16 + initial string length).
// • ensureCapacity(int minimumCapacity) – Ensures the internal buffer is at least the specified size.
// • trimToSize() – Shrinks the internal storage capacity down to match the actual length().
// • setLength(int newLength) – Truncates or pads the sequence with null characters (\u0000) to match newLength.

// Shared Inspection & Conversion Methods

// • length() – Returns the current number of characters.
// • charAt(int index) – Returns the character at index.
// • indexOf(String str) / lastIndexOf(String str) – Finds the index of a substring.
// • substring(int start) / substring(int start, int end) – Extracts a String slice without modifying the builder/buffer.
// • toString() – Converts the mutable sequence back into an immutable String.

    }
}
