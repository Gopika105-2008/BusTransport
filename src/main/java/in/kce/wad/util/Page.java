package in.kce.wad.util;

public class Page {
    private static final String REG_NO = "721225ITDA13";

    public static String footer() {
        return "<hr><small>Student: " + REG_NO + " | Server time: " + new java.util.Date() + "</small>";
    }

    public static String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}