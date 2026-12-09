package rebuild.com.github.weisj.jsvg.rh.attributes.transform;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/transform/TransformBox.class
public final class TransformBoxDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;>;Lcom/github/weisj/jsvg/rh/attributes/HasMatchName;", "java/lang/Enum", new String[] { "com/github/weisj/jsvg/rh/attributes/HasMatchName" });

classWriter.visitSource("TransformBox.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "FillBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "StrokeBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ViewBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "matchName", "Ljava/lang/String;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "(Ljava/lang/String;)V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 0);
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
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "matchName", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(43, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("matchName", "Ljava/lang/String;", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "matchName", "()Ljava/lang/String;", null, null);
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
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "matchName", "Ljava/lang/String;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "FillBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "StrokeBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "ViewBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("FillBox");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("fill-box");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "FillBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("StrokeBox");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("stroke-box");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "StrokeBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(35, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ViewBox");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("view-box");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "ViewBox", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(32, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformBox", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformBox;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
