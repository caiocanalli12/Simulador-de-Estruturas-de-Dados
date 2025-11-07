package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import static br.com.davidbuzatto.jsge.core.engine.EngineFrame.BLACK;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.imgui.GuiButton;
import br.com.davidbuzatto.jsge.imgui.GuiInputDialog;
import br.com.davidbuzatto.jsge.math.Vector2;
import java.awt.Color;

public class Lista extends EngineFrame {
    
    private int[] elementos;
    private int contador;
    
    private Color corFundo;
    
    private GuiButton inserir;
    private GuiButton removerUltimo;
    private GuiButton removerPos;
    private GuiInputDialog inputValor;
    private GuiInputDialog inputPos;
    
    private Rectangle contorno;
    private Rectangle rec;
    
    private boolean aguardandoValor = false;
    private boolean aguardandoPosicao = false;
    
    public Lista() {
        super(800, 450, "Lista", 60, true);
    }

    @Override
    public void create() {
        corFundo = new Color(153, 153, 255);
        
        elementos = new int[10];
        contador = 0;
        
        inserir = new GuiButton(100, 350, 100, 40, "Inserir", this);
        removerUltimo = new GuiButton(250, 350, 150, 40, "Remover último", this);
        removerPos = new GuiButton(450, 350, 150, 40, "Remover pos", this);
        
        inputValor = new GuiInputDialog("Digite o valor:", "", "Cancelar", true, this);
        inputPos = new GuiInputDialog("Digite a posição:", "", "Cancelar", true, this);
        
        contorno = new Rectangle(150, 80, 100, 250);
        rec = new Rectangle(contorno.x - 5, contorno.y - 5,
                            contorno.width + 10, contorno.height + 10);
    }

    @Override
    public void update(double delta) {
        
        inserir.update(delta);
        removerUltimo.update(delta);
        removerPos.update(delta);
        inputValor.update(delta);
        inputPos.update(delta);
        
        
        if (inserir.isMousePressed()) {
            aguardandoValor = true;
            aguardandoPosicao = false;
            inputValor.setText("");
            inputValor.show();
        }
        
        
        if (removerPos.isMousePressed()) {
            aguardandoValor = false;
            aguardandoPosicao = true;
            inputPos.setText("");
            inputPos.show();
        }
        
        
        if (inputValor.isCancelButtonPressed() || inputValor.isCloseButtonPressed()) {
            aguardandoValor = false;
            inputValor.hide();
        }
        if (inputPos.isCancelButtonPressed() || inputPos.isCloseButtonPressed()) {
            aguardandoPosicao = false;
            inputPos.hide();
        }
        
        //insere valor (tipo o push)
        if ((inputValor.isOkButtonPressed() || inputValor.isEnterKeyPressed()) && aguardandoValor) {
            String valor = inputValor.getValue();
            try {
                int num = Integer.parseInt(valor);
                if (contador < elementos.length) {
                    elementos[contador] = num;
                    contador++;
                    inputValor.hide();
                    aguardandoValor = false;
                } else {
                    inputValor.setText("⚠️ Lista cheia!");
                }
            } catch (NumberFormatException e) {
                inputValor.setText("⚠️ Precisa ser inteiro!");
            }
        }
        
        //remove ultima posicao (pop)
        if (removerUltimo.isMousePressed()) {
            if (contador > 0) {
                contador--;
            }
        }
        
        //posicao
        if ((inputPos.isOkButtonPressed() || inputPos.isEnterKeyPressed()) && aguardandoPosicao) {
            String valor = inputPos.getValue();
            try {
                int pos = Integer.parseInt(valor);
                if (pos >= 0 && pos < contador) {
                    for (int i = pos; i < contador - 1; i++) {
                        elementos[i] = elementos[i + 1];
                    }
                    contador--;
                    inputPos.hide();
                    aguardandoPosicao = false;
                } else {
                    inputPos.setText("⚠️ Posição inválida!");
                }
            } catch (NumberFormatException e) {
                inputPos.setText("⚠️ Precisa ser inteiro!");
            }
        }
    }
    
    @Override
    public void draw() {
        clearBackground(corFundo);
        
        inserir.draw();
        removerUltimo.draw();
        removerPos.draw();
        
        inputValor.draw();
        inputPos.draw();
        
        
        drawRectangle(rec, BLACK);
        contorno.draw(this, BLACK);

        
        double tamanhoElemento = contorno.height / elementos.length;
        for (int i = 0; i < elementos.length; i++) {
            double yPos = contorno.y + contorno.height - (i + 1) * tamanhoElemento;
            double xPos = contorno.x;

            
            drawRectangle(new Rectangle(xPos, yPos, contorno.width, tamanhoElemento), BLACK);

            if (i < contador) {
                drawText(Integer.toString(elementos[i]),
                        new Vector2(xPos + 10, yPos + (tamanhoElemento / 2) - 5),
                        20, BLACK);
            }
        }
        
        drawText("LISTA DE 10 ELEMENTOS", 400, 100, 30, BLACK);
        drawText("Caio Canalli\nOrientação e Engine: Prof. Dr. David Buzatto",
                 10, 430, 10, BLACK);
    }
    
    public static void main(String[] args) {
        new Lista();
    }
}