package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.imgui.GuiButton;
import br.com.davidbuzatto.jsge.imgui.GuiInputDialog;
import br.com.davidbuzatto.jsge.math.Vector2;
import java.awt.Color;

public class Pilha extends EngineFrame {

    private Color corFundo;

    private int[] elementos;
    private int top;
    private int contador;

    private GuiInputDialog inputPush;
    private GuiButton push;
    private GuiButton pop;

    private Rectangle contorno;
    private Rectangle rec;

    public Pilha() {
        super(800, 450, "Pilha", 60, true);
    }

    @Override
    public void create() {

        corFundo = new Color(153, 255, 153);
        
        elementos = new int[10];
        contador = 0;
        top = 0;

        push = new GuiButton(150, 350, 100, 50, "Push", this);
        pop = new GuiButton(300, 350, 100, 50, "Pop", this);
        inputPush = new GuiInputDialog("Inserir números", "", "Cancelar", true, this);

        contorno = new Rectangle(150, 50, 100, 250);
        rec = new Rectangle(contorno.x - 5, contorno.y - 5,
                contorno.width + 10, contorno.height + 10);
    }

    @Override
    public void update(double delta) {

        push.update(delta);
        pop.update(delta);
        inputPush.update(delta);

        // abrir input
        if (push.isMousePressed()) {
            inputPush.setText("");
            inputPush.show();
        }

        if (inputPush.isCloseButtonPressed() || inputPush.isCancelButtonPressed()) {
            inputPush.hide();
            inputPush.setText("");
        }

        // push
        if ((inputPush.isOkButtonPressed() || inputPush.isEnterKeyPressed()) && inputPush.isVisible()) {
            String valor = inputPush.getValue();
            if (valor != null) {
                valor = valor.trim();

                try {
                    int numero = Integer.parseInt(valor);

                    if (contador < elementos.length) {
                        elementos[contador] = numero;
                        top = numero;
                        contador++;
                        inputPush.hide();
                    } else {
                        inputPush.setText("⚠️ Pilha cheia!");    //coloquei um emoji e deu certo, ele desenhou
                    }

                } catch (NumberFormatException e) {
                    inputPush.setText("⚠️ Precisa ser um número inteiro");
                }
            }
        }

        // pop
        if (pop.isMousePressed()) {
            
            if (contador > 0) {
                
                contador--;
                
                if (contador > 0) {
                    
                    top = elementos[contador - 1];
                } else {
                    
                    top = 0;
                }
                
            } else {
                
                inputPush.setText("⚠️ Pilha vazia!");
                inputPush.show();
            }
        }
    }

    @Override
    public void draw() {

        clearBackground(corFundo);

        push.draw();
        pop.draw();
        inputPush.draw();

        drawRectangle(rec, BLACK);
        desenharPilha(contorno, elementos);
        
        drawText("PILHA DE 10 ELEMENTOS", 400, 100, 30, BLACK);
        drawText("Caio Canalli\nOrientação e Engine: Prof. Dr. David Buzatto", 10, 430, 10, BLACK);
    }

    //parecido com a do rodrigo, desenha um pilha de 10 elementos
    private void desenharPilha(Rectangle contorno, int[] array) {

        contorno.draw(this, BLACK);
        double tamanhoElemento = contorno.height / elementos.length;

        for (int i = 0; i < contador; i++) {
            double yPos = contorno.y + contorno.height - (i + 1) * tamanhoElemento;
            double xPos = contorno.x + 10;

            drawText(Integer.toString(elementos[i]), new Vector2(xPos, yPos + 7), 20, BLACK);

            drawRectangle(new Rectangle(contorno.x, yPos, contorno.width, tamanhoElemento), BLACK);
        }

        if (contador > 0) {
            drawText("Topo: " + top, new Vector2(contorno.x + 150, contorno.y + 10), 20, BLACK);
        }
    }

    public static void main(String[] args) {
        new Pilha();
    }
}