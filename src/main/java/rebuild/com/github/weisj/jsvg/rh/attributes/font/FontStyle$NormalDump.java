package rebuild.com.github.weisj.jsvg.rh.attributes.font;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal.class
public final class FontStyle$NormalDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal", null, "com/github/weisj/jsvg/rh/attributes/font/FontStyle", null);

classWriter.visitSource("FontStyle.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal", "com/github/weisj/jsvg/rh/attributes/font/FontStyle", "Normal", ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/FontStyle$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "INSTANCE", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;", null, null);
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
methodVisitor = classWriter.visitMethod(0, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/FontStyle", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$1;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitLdcInsn("Normal");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "equals", "(Ljava/lang/Object;)Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("obj", "Ljava/lang/Object;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hashCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Object", "hashCode", "()I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$000", "()Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal", "INSTANCE", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(63, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal", "INSTANCE", "Lcom/github/weisj/jsvg/rh/attributes/font/FontStyle$Normal;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
