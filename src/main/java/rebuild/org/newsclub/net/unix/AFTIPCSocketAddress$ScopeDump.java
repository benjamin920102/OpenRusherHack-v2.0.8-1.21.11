package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFTIPCSocketAddress$Scope.class
public final class AFTIPCSocketAddress$ScopeDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", null, "org/newsclub/net/unix/NamedInteger", null);

classWriter.visitSource("AFTIPCSocketAddress.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/eclipse/jdt/annotation/NonNullByDefault;", false);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "org/newsclub/net/unix/AFTIPCSocketAddress", "Scope", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("org/newsclub/net/unix/NamedInteger$UndefinedValueConstructor", "org/newsclub/net/unix/NamedInteger", "UndefinedValueConstructor", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "serialVersionUID", "J", null, new Long(1L));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SCOPE_CLUSTER", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SCOPE_NODE", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "SCOPE_NOT_SPECIFIED", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "VALUES", "[Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, null);
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, TypePath.fromString("["), "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(I)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(243, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/NamedInteger", "<init>", "(I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(244, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("id", "I", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(247, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/NamedInteger", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(248, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("id", "I", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "ofValue", "(I)Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(257, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "VALUES", "[Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;");
methodVisitor.visitInvokeDynamicInsn("newInstance", "()Lorg/newsclub/net/unix/NamedInteger$UndefinedValueConstructor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(I)Lorg/newsclub/net/unix/NamedInteger;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "<init>", "(I)V", false), Type.getType("(I)Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;")});
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "ofValue", "([Lorg/newsclub/net/unix/NamedInteger;Lorg/newsclub/net/unix/NamedInteger$UndefinedValueConstructor;I)Lorg/newsclub/net/unix/NamedInteger;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("v", "I", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(236, label0);
methodVisitor.visitInsn(ICONST_3);
{
annotationVisitor0 = methodVisitor.visitInsnAnnotation(1140850688, TypePath.fromString("["), "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitTypeInsn(ANEWARRAY, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SCOPE_NOT_SPECIFIED");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "SCOPE_NOT_SPECIFIED", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SCOPE_CLUSTER");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "SCOPE_CLUSTER", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SCOPE_NODE");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "SCOPE_NODE", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "init", "([Lorg/newsclub/net/unix/NamedInteger;)[Lorg/newsclub/net/unix/NamedInteger;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;");
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$Scope", "VALUES", "[Lorg/newsclub/net/unix/AFTIPCSocketAddress$Scope;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
