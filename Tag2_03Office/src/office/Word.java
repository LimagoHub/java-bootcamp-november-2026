package office;

public class Word extends WordPad implements Document{

    @Override
    public void drucken() {
        System.out.println("Hier druckt Word" );
    }
}
