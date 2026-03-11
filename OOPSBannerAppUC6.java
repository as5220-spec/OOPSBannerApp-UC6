public class OOPSBannerAppUC6 {

    static String[] letterO() {
        return new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };
    }

    static String[] letterP() {
        return new String[]{
                "*****",
                "*   *",
                "*   *",
                "*****",
                "*    ",
                "*    ",
                "*    "
        };
    }

    static String[] letterS() {
        return new String[]{
                " *****",
                "*     ",
                "*     ",
                " *****",
                "      *",
                "      *",
                " *****"
        };
    }

    public static void main(String[] args) {

        String[] O = letterO();
        String[] P = letterP();
        String[] S = letterS();

        for (int i = 0; i < 7; i++) {
            System.out.println(O[i] + "  " + O[i] + "  " + P[i] + "  " + S[i]);
        }
    }
}


