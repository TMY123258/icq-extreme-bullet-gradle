package android.xml;

public class XmlPullParserException extends Exception {
    public XmlPullParserException(String detailMessage, Throwable throwable) {
        super(detailMessage, throwable);
    }
    public XmlPullParserException(String detailMessage) {
        super(detailMessage);
    }
    public XmlPullParserException(Throwable throwable) {
        super(throwable);
    }
    public XmlPullParserException() {
        super();
    }
}
