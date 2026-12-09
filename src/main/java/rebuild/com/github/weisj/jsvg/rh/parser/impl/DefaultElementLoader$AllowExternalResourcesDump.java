package rebuild.com.github.weisj.jsvg.rh.parser.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources.class
public final class DefaultElementLoader$AllowExternalResourcesDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;>;", "java/lang/Enum", null);

classWriter.visitSource("DefaultElementLoader.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader", "AllowExternalResources", ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DENY", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ALLOW", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "$VALUES", "[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources");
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
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "DENY", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "ALLOW", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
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
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DENY");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "DENY", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(38, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ALLOW");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "ALLOW", "Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "$values", "()[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources", "$VALUES", "[Lcom/github/weisj/jsvg/rh/parser/impl/DefaultElementLoader$AllowExternalResources;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
