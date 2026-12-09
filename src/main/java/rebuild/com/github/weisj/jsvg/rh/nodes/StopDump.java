package rebuild.com.github.weisj.jsvg.rh.nodes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/Stop.class
public final class StopDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/Stop", null, "com/github/weisj/jsvg/rh/nodes/AbstractSVGNode", null);

classWriter.visitSource("Stop.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/ElementCategories;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Gradient");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/PermittedContent;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("anyOf");
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/animation/Animate;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/animation/Set;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Ljava/lang/String;", null, "stop");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "color", "Ljava/awt/Color;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "offset", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "path", "Lcom/github/weisj/jsvg/rh/geometry/path/BezierPathCommand;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(45, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/AbstractSVGNode", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/PaintParser", "DEFAULT_COLOR", "Ljava/awt/Color;");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "color", "Ljava/awt/Color;");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label2, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tagName", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitLdcInsn("stop");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "color", "()Ljava/awt/Color;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "color", "Ljava/awt/Color;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "offset", "()Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "offset", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "bezierCommand", "()Lcom/github/weisj/jsvg/rh/geometry/path/BezierPathCommand;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "path", "Lcom/github/weisj/jsvg/rh/geometry/path/BezierPathCommand;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/AbstractSVGNode", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("stop-color");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getColor", "(Ljava/lang/String;)Ljava/awt/Color;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(73, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("stop-opacity");
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/size/Percentage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Color", "getAlpha", "()I", false);
methodVisitor.visitInsn(I2F);
methodVisitor.visitLdcInsn(new Float("255.0"));
methodVisitor.visitInsn(FDIV);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "<init>", "(F)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPercentage", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;)Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "value", "()F", false);
methodVisitor.visitVarInsn(FSTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(74, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ColorUtil", "withAlpha", "(Ljava/awt/Color;F)Ljava/awt/Color;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "color", "Ljava/awt/Color;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(75, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("offset");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPercentage", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;)Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "offset", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(76, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("path");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getValue", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(77, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/path/PathParser");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/path/PathParser", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/path/PathParser", "parseMeshCommand", "()Lcom/github/weisj/jsvg/rh/geometry/path/BezierPathCommand;", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"com/github/weisj/jsvg/rh/nodes/Stop", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/awt/Color", Opcodes.FLOAT, "java/lang/String"}, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Stop"});
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"com/github/weisj/jsvg/rh/nodes/Stop", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "java/awt/Color", Opcodes.FLOAT, "java/lang/String"}, 2, new Object[] {"com/github/weisj/jsvg/rh/nodes/Stop", "com/github/weisj/jsvg/rh/geometry/path/BezierPathCommand"});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "path", "Lcom/github/weisj/jsvg/rh/geometry/path/BezierPathCommand;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(78, label9);
methodVisitor.visitInsn(RETURN);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label10, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label10, 1);
methodVisitor.visitLocalVariable("c", "Ljava/awt/Color;", null, label2, label10, 2);
methodVisitor.visitLocalVariable("opacity", "F", null, label3, label10, 3);
methodVisitor.visitLocalVariable("pathData", "Ljava/lang/String;", null, label6, label10, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Stop{color=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "color", "Ljava/awt/Color;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", offset=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/Stop", "offset", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/Stop;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
