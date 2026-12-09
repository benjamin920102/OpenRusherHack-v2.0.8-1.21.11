package rebuild.com.github.weisj.jsvg.rh.attributes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase.class
public final class PaintOrder$PhaseDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;>;", "java/lang/Enum", null);

classWriter.visitSource("PaintOrder.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "Phase", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "FILL", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "STROKE", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MARKERS", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "FILL", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "STROKE", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "MARKERS", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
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
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("FILL");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "FILL", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("STROKE");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "STROKE", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(41, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MARKERS");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "MARKERS", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(38, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
