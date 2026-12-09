package rebuild.org.rusherhack.net.fabricmc.mapping.reader.v2;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor.class
public final class TinyVisitorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor", null, "java/lang/Object", null);

classWriter.visitSource("TinyVisitor.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "start", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyMetadata;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("metadata", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyMetadata;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pushClass", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(55, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pushField", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;Ljava/lang/String;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("descriptor", "Ljava/lang/String;", null, label0, label1, 2);
methodVisitor.visitMaxs(0, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pushMethod", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;Ljava/lang/String;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("descriptor", "Ljava/lang/String;", null, label0, label1, 2);
methodVisitor.visitMaxs(0, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pushParameter", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;I)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("localVariableIndex", "I", null, label0, label1, 2);
methodVisitor.visitMaxs(0, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pushLocalVariable", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;III)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(105, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("name", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("localVariableIndex", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("localVariableStartOffset", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("localVariableTableIndex", "I", null, label0, label1, 4);
methodVisitor.visitMaxs(0, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pushComment", "(Ljava/lang/String;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(116, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("comment", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pop", "(I)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("count", "I", null, label0, label1, 1);
methodVisitor.visitMaxs(0, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
