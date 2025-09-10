package calculator;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Very simple Calculator, can only make one operation at a time.
 */
public class MyCalculator extends WindowAdapter implements ActionListener {

	public MyCalculator() {
		f = new Frame("Calculator");
		// Instantiating Components

		l1 = new Label();
		l1.setBackground(Color.LIGHT_GRAY);
		l1.setBounds(50, 50, 260, 60);
		createValueButtons();
		createActionButtons();
		f.addWindowListener(this);

		// Add all to frame
		f.add(l1);
		for (Button b : valueButtonList) {
			f.add(b);
		}
		for (Button b : actionButtonMap.values()) {
			f.add(b);
		}
		f.add(bback);
		f.add(bcalc);
		f.add(bclr);
		f.add(bneg);
		f.add(bpts);

		f.setSize(360, 500);
		f.setLayout(null);

		f.setVisible(true);

	}

	/*
	 * Public methods
	 */

	/**
	 * Describe what the buttons must do
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		// Check if action is from valueButton
		for (Button b : valueButtonList) {
			if (e.getSource() == b) {
				simpleActionListener(b);
			}
		}

		// Check if from action
		// Add decimal point
		if (e.getSource() == bpts) {
			simpleActionListener(bpts);
		}
		// Add Negative value
		if (e.getSource() == bneg) {
			labelString = l1.getText();
			localString = "-" + labelString;
			l1.setText(localString);
		}

		// Arithmetic operation

		for (Button b : actionButtonMap.values()) {
			if (e.getSource() == b) {
				arithmeticActionListener(b);
			}
		}

		// result
		if (e.getSource() == bcalc) {
			System.out.println("Do the maths");
			try {
				num2 = Double.parseDouble(l1.getText());
			} catch (NumberFormatException f) {
				l1.setText("Missing Number");
				return;
			}
			double res = 0;
			switch (operand) {
			case "+":
				res = num1 + num2;
				break;
			case "-":
				res = num1 - num2;

				break;
			case "*":
				res = num1 * num2;

				break;
			case "/":
				res = num1 / num2;

				break;
			case "%":
				res = num1 % num2;
				break;
			default:
				res = 0;
				break;
			}
			l1.setText(String.valueOf(res));
		}
		
		
		//Deleting ALL
		if(e.getSource()==bclr)
		{
			num1=0;
			num2=0;
			operand=null;
			localString="";
			l1.setText(localString);
		}
		
		if(e.getSource()==bback)
		{
			labelString = l1.getText();
			try {
				localString = labelString.substring(0,labelString.length()-1);
			}catch(StringIndexOutOfBoundsException f) {return;}
			l1.setText(localString);

		}

	}

	public void windowClosing(WindowEvent e) {
		f.dispose();
	}

	/*
	 * private methods
	 */

	private void simpleActionListener(Button b) {
		System.out.println("IN" + b.getLabel());
		labelString = l1.getText();
		localString = labelString + b.getLabel();
		l1.setText(localString);
	}

	private void arithmeticActionListener(Button b) {

		try {
			num1 = Double.parseDouble(l1.getText());
		} catch (NumberFormatException f) {
			l1.setText("Invalid Format");
			return;
		}
		operand = b.getLabel(); 
		localString = "";
		l1.setText(localString);

	}

	private void createValueButtons() {

		int localPosX = 0;
		int localPosY = 0;
		for (int i = 1; i <= TOTAL_NUMBER; i++) {
			if (i == 10) { // 0 has no logic where it's placed so it's hard coded
				Button b = new Button("0");
				b.addActionListener(this);
				b.setBounds(startingPositionX + Offset * ++localPosX, startingPositionY + Offset, buttonSize, buttonSize);
				valueButtonList.add(b);
				break;
			}
			Button b = new Button("" + i);

			b.addActionListener(this);
//			System.out.println("Button " + i + " value local X: " + localPosX + " Y : " + localPosY);
//			System.out.println("Button " + i + " positions X ->" + (startingPositionX + 70 * localPosX));
//			System.out.println("Button " + i + " positions Y ->" + (startingPositionY - 70 * localPosY));

			b.setBounds(startingPositionX + Offset * localPosX, startingPositionY - Offset * localPosY, buttonSize, buttonSize);
			localPosX++;
			if (localPosX == 3) {
				localPosX = 0;
				localPosY++;
			}

			valueButtonList.add(b);
		}

	}

	private void createActionButtons() {

		//Are not in a list because all have a different implementation
		bneg = new Button("+/-");
		bneg.setBounds(50, 410, 50, 50);
		bneg.addActionListener(this);
		bpts = new Button(".");
		bpts.setBounds(190, 410, 50, 50);
		bpts.addActionListener(this);

		bback = new Button("back");
		bback.setBounds(120, 130, 50, 50);
		bback.addActionListener(this);

		bcalc = new Button("=");
		bcalc.setBounds(260, 410, 50, 50);
		bcalc.addActionListener(this);

		bclr = new Button("CE");
		bclr.setBounds(50, 130, 50, 50);
		bclr.addActionListener(this);
		
		//All added in a Map because they work the same way
		//A List could have been enough since the button have a Label
		//Position are hard coded because it's a pain
		Button badd = new Button("+");
		badd.setBounds(260, 340, 50, 50);
		Button bsub = new Button("-");
		bsub.setBounds(260, 270, 50, 50);
		Button bmult = new Button("*");
		bmult.setBounds(260, 200, 50, 50);
		Button bdiv = new Button("/");
		bdiv.setBounds(260, 130, 50, 50);
		Button bmod = new Button("%");
		bmod.setBounds(190, 130, 50, 50);

		actionButtonMap.put("add", badd);
		actionButtonMap.put("sub", bsub);
		actionButtonMap.put("mult", bmult);
		actionButtonMap.put("div", bdiv);
		actionButtonMap.put("mod", bmod);
	

		for (Button b : actionButtonMap.values()) {
			b.addActionListener(this);
		}

	}

	/*
	 * Variables
	 */
	//Operation variable
	double num1, num2;
	String operand;
	// UI
	Button bcalc, bclr, bback, bpts, bneg;
	Frame f;
	Label l1;
	List<Button> valueButtonList = new ArrayList<Button>(10);
	Map<String, Button> actionButtonMap = new HashMap<String, Button>(10);
	//String manipulation
	String localString;
	String labelString;
	
	// Constants
	final int TOTAL_NUMBER = 10; // from 0 to 9
	// Starting postitions
	final int buttonSize = 50;
	final int startingPositionX = 50;
	final int startingPositionY = 340;
	final int Offset = 70;
	

}
