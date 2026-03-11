public class MoveHash {

    public static void main(String[] args) {

        String s = "Move#Hash#to#Front";

        int count = 0;
        String result = "";

        for (char c : s.toCharArray()) {

            if (c == '#')
                count++;
            else
                result += c;
        }

        String hashes = "";

        for (int i = 0; i < count; i++)
            hashes += "#";

        System.out.println(hashes + result);
    }
}