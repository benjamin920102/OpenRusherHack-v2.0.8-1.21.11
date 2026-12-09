package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFTIPCSocketAddress$1.class
public final class AFTIPCSocketAddress$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/AFTIPCSocketAddress$1", "Lorg/newsclub/net/unix/AFSocketAddressConfig<Lorg/newsclub/net/unix/AFTIPCSocketAddress;>;", "org/newsclub/net/unix/AFSocketAddressConfig", null);

classWriter.visitSource("AFTIPCSocketAddress.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/AFTIPCSocketAddress", "addressFamily", "()Lorg/newsclub/net/unix/AFAddressFamily;");

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor", "org/newsclub/net/unix/AFSocketAddress", "AFSocketAddressConstructor", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFTIPCSocketAddress$1", null, null, 0);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(646, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketAddressConfig", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "parseURI", "(Ljava/net/URI;I)Lorg/newsclub/net/unix/AFTIPCSocketAddress;", null, new String[] { "java/net/SocketException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(650, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress", "of", "(Ljava/net/URI;I)Lorg/newsclub/net/unix/AFTIPCSocketAddress;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("u", "Ljava/net/URI;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("port", "I", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "addressConstructor", "()Lorg/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor;", "()Lorg/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor<Lorg/newsclub/net/unix/AFTIPCSocketAddress;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(655, label0);
methodVisitor.visitInvokeDynamicInsn("newAFSocketAddress", "()Lorg/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(I[BLjava/nio/ByteBuffer;)Lorg/newsclub/net/unix/AFSocketAddress;"), new Handle(Opcodes.H_INVOKESTATIC, "org/newsclub/net/unix/AFTIPCSocketAddress$1", "lambda$addressConstructor$0", "(I[BLjava/nio/ByteBuffer;)Lorg/newsclub/net/unix/AFTIPCSocketAddress;", false), Type.getType("(I[BLjava/nio/ByteBuffer;)Lorg/newsclub/net/unix/AFTIPCSocketAddress;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "selectorProviderClassname", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(660, label0);
methodVisitor.visitLdcInsn("org.newsclub.net.unix.tipc.AFTIPCSelectorProvider");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "uriSchemes", "()Ljava/util/Set;", "()Ljava/util/Set<Ljava/lang/String;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(665, label0);
methodVisitor.visitTypeInsn(NEW, "java/util/HashSet");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/String");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLdcInsn("tipc");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitLdcInsn("http+tipc");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("https+tipc");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Arrays", "asList", "([Ljava/lang/Object;)Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashSet", "<init>", "(Ljava/util/Collection;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(6, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "parseURI", "(Ljava/net/URI;I)Lorg/newsclub/net/unix/AFSocketAddress;", null, new String[] { "java/net/SocketException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(646, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFTIPCSocketAddress$1", "parseURI", "(Ljava/net/URI;I)Lorg/newsclub/net/unix/AFTIPCSocketAddress;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$addressConstructor$0", "(I[BLjava/nio/ByteBuffer;)Lorg/newsclub/net/unix/AFTIPCSocketAddress;", null, new String[] { "java/net/SocketException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(655, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFTIPCSocketAddress");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFTIPCSocketAddress", "<init>", "(I[BLjava/nio/ByteBuffer;Lorg/newsclub/net/unix/AFTIPCSocketAddress$1;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x$0", "I", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x$1", "[B", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x$2", "Ljava/nio/ByteBuffer;", null, label0, label1, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
