package rebuild.com.github.weisj.jsvg.rh.nodes.text;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji.class
public final class AbstractGlyphRun$PaintableEmojiDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", null, "java/lang/Object", null);

classWriter.visitSource("AbstractGlyphRun.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun", "PaintableEmoji", ACC_PUBLIC | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "transform", "Ljava/awt/geom/AffineTransform;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;Ljava/awt/geom/AffineTransform;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(98, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(99, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(100, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "transform", "Ljava/awt/geom/AffineTransform;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(101, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("transform", "Ljava/awt/geom/AffineTransform;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "render", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(104, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "transform", "Ljava/awt/geom/AffineTransform;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "applyTransform", "(Ljava/awt/geom/AffineTransform;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(105, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/font/SVGFont", "size", "()I", true);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(109, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/util/SystemUtil", "isMacOS", "Z");
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label3);
methodVisitor.visitIntInsn(BIPUSH, 100);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitLdcInsn(new Integer(2147483647));
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(111, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "transform", "()Ljava/awt/geom/AffineTransform;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "getScaleY", "()D", false);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DCMPL);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFLE, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(113, label7);
methodVisitor.visitLdcInsn(new Float("0.9"));
methodVisitor.visitVarInsn(FSTORE, 5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(114, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;");
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph", "largeBitmap", "Ljava/awt/image/BufferedImage;");
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(116, label10);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil", "createCompatibleTransparentImage", "(II)Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(117, label11);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getGraphics", "()Ljava/awt/Graphics;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(118, label12);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics", "getFont", "()Ljava/awt/Font;", false);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Font", "deriveFont", "(F)Ljava/awt/Font;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics", "setFont", "(Ljava/awt/Font;)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(120, label13);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph", "codepoint", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2I);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics", "drawString", "(Ljava/lang/String;II)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(121, label14);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics", "dispose", "()V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(122, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph", "largeBitmap", "Ljava/awt/image/BufferedImage;");
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(124, label9);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.INTEGER, Opcodes.FLOAT}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(I2D);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "scale", "(DD)V", true);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(125, label16);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2F);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2I);
methodVisitor.visitInsn(INEG);
methodVisitor.visitInsn(I2D);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "translate", "(DD)V", true);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(126, label17);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;");
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph", "largeBitmap", "Ljava/awt/image/BufferedImage;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "drawImage", "(Ljava/awt/image/BufferedImage;)V", true);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(127, label18);
Label label19 = new Label();
methodVisitor.visitJumpInsn(GOTO, label19);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(128, label6);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/renderer/output/impl/Graphics2DOutput");
methodVisitor.visitJumpInsn(IFEQ, label19);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(129, label20);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/renderer/output/impl/Graphics2DOutput");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/output/impl/Graphics2DOutput", "graphics", "()Ljava/awt/Graphics2D;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(130, label21);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "getFont", "()Ljava/awt/Font;", false);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(I2F);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Font", "deriveFont", "(F)Ljava/awt/Font;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "setFont", "(Ljava/awt/Font;)V", false);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(131, label22);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji", "glyph", "Lcom/github/weisj/jsvg/rh/nodes/text/EmojiGlyph;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/text/EmojiGlyph", "codepoint", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "drawString", "(Ljava/lang/String;II)V", false);
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(134, label19);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLocalVariable("bitmap", "Ljava/awt/image/BufferedImage;", null, label11, label9, 6);
methodVisitor.visitLocalVariable("g", "Ljava/awt/Graphics;", null, label12, label9, 7);
methodVisitor.visitLocalVariable("baselinePosition", "F", null, label8, label18, 5);
methodVisitor.visitLocalVariable("g", "Ljava/awt/Graphics2D;", null, label21, label19, 5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/text/AbstractGlyphRun$PaintableEmoji;", null, label0, label23, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label23, 1);
methodVisitor.visitLocalVariable("font", "Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;", null, label0, label23, 2);
methodVisitor.visitLocalVariable("fontSize", "I", null, label2, label23, 3);
methodVisitor.visitLocalVariable("maxFontSize", "I", null, label5, label23, 4);
methodVisitor.visitMaxs(7, 8);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
