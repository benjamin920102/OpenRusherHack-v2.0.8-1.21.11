package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFUNIXSocketPair.class
public final class AFUNIXSocketPairDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/AFUNIXSocketPair", "<T::Lorg/newsclub/net/unix/AFSomeSocket;>Lorg/newsclub/net/unix/AFSocketPair<TT;>;", "org/newsclub/net/unix/AFSocketPair", null);

classWriter.visitSource("AFUNIXSocketPair.java", null);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)V", "(TT;TT;)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(30, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketPair", "<init>", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(31, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketPair;", "Lorg/newsclub/net/unix/AFUNIXSocketPair<TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("socket1", "Lorg/newsclub/net/unix/AFSomeSocket;", "TT;", label0, label2, 1);
methodVisitor.visitLocalVariable("socket2", "Lorg/newsclub/net/unix/AFSomeSocket;", "TT;", label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "open", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", "()Lorg/newsclub/net/unix/AFUNIXSocketPair<Lorg/newsclub/net/unix/AFUNIXSocketChannel;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "provider", "()Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openSocketChannelPair", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "openDatagram", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", "()Lorg/newsclub/net/unix/AFUNIXSocketPair<Lorg/newsclub/net/unix/AFUNIXDatagramChannel;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "provider", "()Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openDatagramChannelPair", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
