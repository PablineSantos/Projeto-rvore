package back;
import java.text.Collator;
import java.util.Locale;

public class Words {
	public static int compare(String s1, String s2) {
        Collator collator = Collator.getInstance(new Locale("pt", "BR"));
        return collator.compare(s1, s2);
    }
}
