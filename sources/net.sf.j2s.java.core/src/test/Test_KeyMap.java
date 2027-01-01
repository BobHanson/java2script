package test;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.Date;

public class Test_KeyMap {
	
    public static void main(String[] args) {
        new Test_KeyMap().test();
    }

    private String ok = "ok";
    private String ok2 = "ok2";
	private JPanel panel;

	static {
    	int i = 3;
        byte hi = (byte)(0xA0 + i);

	}
    private void test() {
    	int i = 3;
        byte hi = (byte)(0xA0 + i);

        JFrame frame = new JFrame("Key Binding Demo");
        panel = new JPanel();
        // 1. Define the Action
        setActions();
        frame.add(panel);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
	}

	private void setActions() {
        String oka = this.ok + "!";
        Action sayHello = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ok += "!?";
                setActions();
                System.out.println("Spacebar pressed! ");
                say(e.toString() + "\n" + oka + "\n" + ok2 + " " + new Date());
                setActions();
                /**
                 * @j2sNative
                 * 
                 * System.out.println("A1 " + this.b$1);
                 */
            }
        };

        Action sayHello2 = getAction();
        // 2. Get the InputMap and ActionMap from a JComponent
        InputMap inputMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = panel.getActionMap();

        // 3. Bind the KeyStroke to an action name, and the name to the Action
        inputMap.put(KeyStroke.getKeyStroke("SPACE"), "helloAction");
        actionMap.put("helloAction", sayHello);
        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "helloAction2");
        actionMap.put("helloAction2", sayHello2);

	}

	private Action getAction() {
        String ok2a = this.ok2 + "!";
        Action sayHello2 = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ok2 += "-?";
                System.out.println("esc pressed!");
                say(e.toString() + "\n" + ok + "\n" + ok2a + " " + new Date());
                setActions();
                /**
                 * @j2sNative
                 * 
                 * System.out.println("A2 " + this.b$1);
                 */
            }
        };
        return sayHello2;
	}

	protected void say(String msg) {
		System.err.println(msg);
	}
}
