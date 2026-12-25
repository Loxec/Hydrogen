package hydrogen.input;

import java.awt.Canvas;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public enum Key {

    // Arrow keys
    UP_ARROW(KeyEvent.VK_UP),
    DOWN_ARROW(KeyEvent.VK_DOWN),
    LEFT_ARROW(KeyEvent.VK_LEFT),
    RIGHT_ARROW(KeyEvent.VK_RIGHT),

    // Letters
    A(KeyEvent.VK_A),
    B(KeyEvent.VK_B),
    C(KeyEvent.VK_C),
    D(KeyEvent.VK_D),
    E(KeyEvent.VK_E),
    F(KeyEvent.VK_F),
    G(KeyEvent.VK_G),
    H(KeyEvent.VK_H),
    I(KeyEvent.VK_I),
    J(KeyEvent.VK_J),
    K(KeyEvent.VK_K),
    L(KeyEvent.VK_L),
    M(KeyEvent.VK_M),
    N(KeyEvent.VK_N),
    O(KeyEvent.VK_O),
    P(KeyEvent.VK_P),
    Q(KeyEvent.VK_Q),
    R(KeyEvent.VK_R),
    S(KeyEvent.VK_S),
    T(KeyEvent.VK_T),
    U(KeyEvent.VK_U),
    V(KeyEvent.VK_V),
    W(KeyEvent.VK_W),
    X(KeyEvent.VK_X),
    Y(KeyEvent.VK_Y),
    Z(KeyEvent.VK_Z),

    // Number row
    DIGIT_0(KeyEvent.VK_0),
    DIGIT_1(KeyEvent.VK_1),
    DIGIT_2(KeyEvent.VK_2),
    DIGIT_3(KeyEvent.VK_3),
    DIGIT_4(KeyEvent.VK_4),
    DIGIT_5(KeyEvent.VK_5),
    DIGIT_6(KeyEvent.VK_6),
    DIGIT_7(KeyEvent.VK_7),
    DIGIT_8(KeyEvent.VK_8),
    DIGIT_9(KeyEvent.VK_9),

    // Function keys
    F1(KeyEvent.VK_F1),
    F2(KeyEvent.VK_F2),
    F3(KeyEvent.VK_F3),
    F4(KeyEvent.VK_F4),
    F5(KeyEvent.VK_F5),
    F6(KeyEvent.VK_F6),
    F7(KeyEvent.VK_F7),
    F8(KeyEvent.VK_F8),
    F9(KeyEvent.VK_F9),
    F10(KeyEvent.VK_F10),
    F11(KeyEvent.VK_F11),
    F12(KeyEvent.VK_F12),

    // Punctuation and common controls
    SPACE(KeyEvent.VK_SPACE),
    ENTER(KeyEvent.VK_ENTER),
    ESCAPE(KeyEvent.VK_ESCAPE),
    BACKSPACE(KeyEvent.VK_BACK_SPACE),
    TAB(KeyEvent.VK_TAB),
    CAPS_LOCK(KeyEvent.VK_CAPS_LOCK),
    SHIFT(KeyEvent.VK_SHIFT),
    CONTROL(KeyEvent.VK_CONTROL),
    ALT(KeyEvent.VK_ALT),
    ALT_GRAPH(KeyEvent.VK_ALT_GRAPH),
    META(KeyEvent.VK_META),
    COMMA(KeyEvent.VK_COMMA),
    PERIOD(KeyEvent.VK_PERIOD),
    SLASH(KeyEvent.VK_SLASH),
    SEMICOLON(KeyEvent.VK_SEMICOLON),
    QUOTE(KeyEvent.VK_QUOTE),
    OPEN_BRACKET(KeyEvent.VK_OPEN_BRACKET),
    CLOSE_BRACKET(KeyEvent.VK_CLOSE_BRACKET),
    BACKSLASH(KeyEvent.VK_BACK_SLASH),
    MINUS(KeyEvent.VK_MINUS),
    EQUALS(KeyEvent.VK_EQUALS),
    BACK_QUOTE(KeyEvent.VK_BACK_QUOTE),

    // Navigation and system keys
    INSERT(KeyEvent.VK_INSERT),
    DELETE(KeyEvent.VK_DELETE),
    HOME(KeyEvent.VK_HOME),
    END(KeyEvent.VK_END),
    PAGE_UP(KeyEvent.VK_PAGE_UP),
    PAGE_DOWN(KeyEvent.VK_PAGE_DOWN),
    PRINT_SCREEN(KeyEvent.VK_PRINTSCREEN),
    SCROLL_LOCK(KeyEvent.VK_SCROLL_LOCK),
    PAUSE_BREAK(KeyEvent.VK_PAUSE),
    NUM_LOCK(KeyEvent.VK_NUM_LOCK),
    CONTEXT_MENU(KeyEvent.VK_CONTEXT_MENU),

    // Numeric keypad
    NUMPAD_0(KeyEvent.VK_NUMPAD0),
    NUMPAD_1(KeyEvent.VK_NUMPAD1),
    NUMPAD_2(KeyEvent.VK_NUMPAD2),
    NUMPAD_3(KeyEvent.VK_NUMPAD3),
    NUMPAD_4(KeyEvent.VK_NUMPAD4),
    NUMPAD_5(KeyEvent.VK_NUMPAD5),
    NUMPAD_6(KeyEvent.VK_NUMPAD6),
    NUMPAD_7(KeyEvent.VK_NUMPAD7),
    NUMPAD_8(KeyEvent.VK_NUMPAD8),
    NUMPAD_9(KeyEvent.VK_NUMPAD9),
    NUMPAD_ADD(KeyEvent.VK_ADD),
    NUMPAD_SUBTRACT(KeyEvent.VK_SUBTRACT),
    NUMPAD_MULTIPLY(KeyEvent.VK_MULTIPLY),
    NUMPAD_DIVIDE(KeyEvent.VK_DIVIDE),
    NUMPAD_DECIMAL(KeyEvent.VK_DECIMAL),

    // Logical actions. Each list contains alternative physical keys.
    FORWARD(List.of(Z, W, UP_ARROW)),
    BACKWARD(List.of(S, DOWN_ARROW)),
    LEFT(List.of(Q, A, LEFT_ARROW)),
    RIGHT(List.of(D, RIGHT_ARROW)),
    JUMP(List.of(SPACE)),
    CROUCH(List.of(C, CONTROL)),
    SPRINT(List.of(SHIFT)),
    INTERACT(List.of(E)),
    RELOAD(List.of(R)),
    INVENTORY(List.of(I)),
    PAUSE(List.of(ESCAPE)),
    CONFIRM(List.of(ENTER, SPACE)),
    CANCEL(List.of(ESCAPE));

    private final int keyCode;
    private final List<Key> bindings;

    Key(int keyCode) {
        this.keyCode = keyCode;
        this.bindings = List.of();
    }

    Key(List<Key> bindings) {
        this.keyCode = KeyEvent.VK_UNDEFINED;
        this.bindings = Collections.unmodifiableList(new ArrayList<>(bindings));
    }

    public int getKeyCode() {
        return keyCode;
    }
    public KeyEvent getKeyEvent() {
        return getKeyEvent(new Canvas());
    }

    public KeyEvent getKeyEvent(Component source) {
        Key physicalKey = isAction() ? bindings.get(0) : this;
        return new KeyEvent(
                source,
                KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(),
                0,
                physicalKey.keyCode,
                KeyEvent.CHAR_UNDEFINED
        );
    }

    public boolean isAction() {
        return keyCode == KeyEvent.VK_UNDEFINED;
    }

    public List<Key> getBindings() {
        return isAction() ? bindings : List.of(this);
    }

    public boolean matches(int awtKeyCode) {
        if (!isAction()) {
            return keyCode == awtKeyCode;
        }

        for (Key binding : bindings) {
            if (binding.matches(awtKeyCode)) {
                return true;
            }
        }
        return false;
    }

    public List<Integer> getKeyCodes() {
        List<Integer> keyCodes = new ArrayList<>();
        for (Key binding : getBindings()) {
            if (binding.isAction()) {
                keyCodes.addAll(binding.getKeyCodes());
            } else {
                keyCodes.add(binding.keyCode);
            }
        }
        return Collections.unmodifiableList(keyCodes);
    }
}
