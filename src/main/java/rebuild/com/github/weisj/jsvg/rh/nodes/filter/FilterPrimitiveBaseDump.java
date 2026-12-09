package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase.class
public final class FilterPrimitiveBaseDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", null, "java/lang/Object", null);
classWriter.visitSource("FilterPrimitiveBase.java", null);
{
fieldVisitor = classWriter.visitField(ACC_FINAL, "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_FINAL, "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_FINAL, "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_FINAL, "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "inputChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "resultChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "colorInterpolation", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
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
methodVisitor.visitLineNumber(47, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(48, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("x");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(49, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("y");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(50, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("width");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("100.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(51, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("height");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("100.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(53, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("in");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getFilterChannelKey", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "inputChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(54, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("result");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getFilterChannelKey", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "resultChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(56, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("color-interpolation-filters");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/ColorInterpolation", "Inherit", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/ColorInterpolation");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "colorInterpolation", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(57, label8);
methodVisitor.visitInsn(RETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label9, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label9, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "colorInterpolation", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;", null, null);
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
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "colorInterpolation", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "colorInterpolation", "(Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;)Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("filterContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "channel", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "getChannel", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("key", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "inputChannel", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "inputChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "channel", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "layoutInput", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "inputChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "get", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "noop", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", null, null);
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
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "inputChannel", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "saveResult", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(77, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "saveLayoutResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "saveResultImpl", "(Ljava/lang/Object;Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(81, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("outputBounds", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("filterLayoutContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "saveResult", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(84, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "saveResultImpl", "(Ljava/lang/Object;Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(85, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("filterContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "saveResultImpl", "(Ljava/lang/Object;Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;)V", "<T:Ljava/lang/Object;>(TT;Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage<TT;>;)V", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(88, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "resultChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(89, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "resultChannel", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(90, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(92, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Object;", "TT;", label0, label4, 1);
methodVisitor.visitLocalVariable("storage", "Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", "Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage<TT;>;", label0, label4, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
