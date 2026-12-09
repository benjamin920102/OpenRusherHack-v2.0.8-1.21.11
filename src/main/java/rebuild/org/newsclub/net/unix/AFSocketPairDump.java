package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketPair.class
public final class AFSocketPairDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/newsclub/net/unix/AFSocketPair", "<T::Lorg/newsclub/net/unix/AFSomeSocket;>Lorg/newsclub/net/unix/CloseablePair<TT;>;", "org/newsclub/net/unix/CloseablePair", null);

classWriter.visitSource("AFSocketPair.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)V", "(TT;TT;)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/CloseablePair", "<init>", "(Ljava/io/Closeable;Ljava/io/Closeable;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketPair;", "Lorg/newsclub/net/unix/AFSocketPair<TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("a", "Lorg/newsclub/net/unix/AFSomeSocket;", "TT;", label0, label2, 1);
methodVisitor.visitLocalVariable("b", "Lorg/newsclub/net/unix/AFSomeSocket;", "TT;", label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;Ljava/io/Closeable;)V", "(TT;TT;Ljava/io/Closeable;)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(49, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/CloseablePair", "<init>", "(Ljava/io/Closeable;Ljava/io/Closeable;Ljava/io/Closeable;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(50, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketPair;", "Lorg/newsclub/net/unix/AFSocketPair<TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("a", "Lorg/newsclub/net/unix/AFSomeSocket;", "TT;", label0, label2, 1);
methodVisitor.visitLocalVariable("b", "Lorg/newsclub/net/unix/AFSomeSocket;", "TT;", label0, label2, 2);
methodVisitor.visitLocalVariable("alsoClose", "Ljava/io/Closeable;", null, label0, label2, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "getSocket1", "()Lorg/newsclub/net/unix/AFSomeSocket;", "()TT;", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(58, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketPair", "getFirst", "()Ljava/io/Closeable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFSomeSocket");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketPair;", "Lorg/newsclub/net/unix/AFSocketPair<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "getSocket2", "()Lorg/newsclub/net/unix/AFSomeSocket;", "()TT;", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketPair", "getSecond", "()Ljava/io/Closeable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFSomeSocket");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketPair;", "Lorg/newsclub/net/unix/AFSocketPair<TT;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
