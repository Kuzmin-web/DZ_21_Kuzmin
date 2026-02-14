import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        FileReader fr = new FileReader("test.txt");
        FileWriter fw = new FileWriter("output.txt");

        int g = 0;
        int s = 0;
        int i;

        while ((i = fr.read()) != -1) {
            char ch = (char) i;

            if ("аеёиоуыэюяАЕЁИОУЫЭЮЯ".indexOf(ch) >= 0) {
                fw.write('а');
                g++;
            } else if ("бвгджзйклмнпрстфхцчшщБВГДЖЗЙКЛМНПРСТФХЦЧШЩ".indexOf(ch) >= 0) {
                fw.write('м');
                s++;
            } else {
                fw.write(ch);
            }
        }

        fr.close();
        fw.close();

        System.out.println("Гласных: " + g);
        System.out.println("Согласных: " + s);
    }
}