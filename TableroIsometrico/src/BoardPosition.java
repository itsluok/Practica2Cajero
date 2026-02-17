public class BoardPosition{
    public static int columnFromLetter(char letter) {
    return Character.toUpperCase(letter) - 'A';
}

public static int rowFromNumber(int number) {
    return number - 1;
}
}
