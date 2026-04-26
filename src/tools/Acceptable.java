package tools;

public interface Acceptable {
    public final String DEV_ID_VALID = "^DEV\\d{3}$";
    public final String NAME_VALID = "^.{2,25}$";
//    public final String PHONE_VALID = "^0\\d{9}$";
    public final String INTEGER_VALID = "^[0-9]+$";
//    public final String POSITIVE_INT_VALID = "^[1-9]\\d*$";
    public final String DOUBLE_VALID = "^[0-9]+(\\.[0-9]+)?$";
//    public final String POSITIVE_DOUBLE_VALID = "^[1-9]\\d*(\\.[0-9]+)?$";
//    public final String EMAIL_VALID = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    public final String PROJECT_ID_VALID = "^PROJ\\d{2}$";
    public final String DATE_VALID = "^\\d{2}/\\d{2}/\\d{4}$";
    

    public static boolean isValid(String data, String pattern){
        return data.matches(pattern);
    }
}
