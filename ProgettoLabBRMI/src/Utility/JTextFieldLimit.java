//Sviluppato da: Michael Ranieri 742501 Varese
package Utility;

import java.awt.*;
import javax.swing.*;
import javax.swing.text.*;

/**estensione della classe plaindocument per limitare il testo da inserire delle textfield*/
public class JTextFieldLimit extends PlainDocument {
	private int limit;

	public JTextFieldLimit(int limit) {
		super();
		this.limit = limit;

	}

	public void insertString(int offset, String str, AttributeSet attr) throws BadLocationException {
		if (str == null)
			return;

		if ((getLength() + str.length()) <= limit) {
			super.insertString(offset, str, attr);
		}
	}
}
