package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/Filter.class
public final class FilterDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
new Part3(classWriter).emit();
new Part4(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/filter/Filter", null, "com/github/weisj/jsvg/rh/nodes/container/ContainerNode", null);
classWriter.visitSource("Filter.java", null);
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/ElementCategories;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/PermittedContent;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("categories");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Descriptive");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "FilterPrimitive");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("anyOf");
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/animation/Animate;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/animation/Set;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "Double", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "ComputeFlags", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "Data", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterBounds", "com/github/weisj/jsvg/rh/nodes/filter/Filter", "FilterBounds", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/Filter$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "com/github/weisj/jsvg/rh/nodes/filter/Filter", "FilterInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/Logger$Level", "com/github/weisj/jsvg/rh/logging/Logger", "Level", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/Filter$SourceAlphaChannel", "com/github/weisj/jsvg/rh/nodes/filter/Filter", "SourceAlphaChannel", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "LOGGER", "Lcom/github/weisj/jsvg/rh/logging/Logger;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Ljava/lang/String;", null, "filter");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_FILTER_COORDINATE_X", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_FILTER_COORDINATE_Y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_FILTER_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEFAULT_FILTER_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "NO_CLIP_BOUNDS", "Ljava/awt/geom/Rectangle2D$Double;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "filterPrimitiveUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "colorInterpolation", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "isValid", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/ContainerNode", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tagName", "()Ljava/lang/String;", null, null);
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
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitLdcInsn("filter");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hasEffect", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(90, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "isValid", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "children", "()Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "isEmpty", "()Z", true);
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label0, label3, 0);
methodVisitor.visitMaxs(1, 1);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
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
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/ContainerNode", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(97, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "isValid", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(98, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "children", "()Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/SVGNode");
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(99, label5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive");
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(100, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive", "isValid", "()Z", true);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNE, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(101, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "isValid", "Z");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(102, label9);
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(104, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(106, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("filterUnits");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/UnitType", "ObjectBoundingBox", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/UnitType");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(107, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("primitiveUnits");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/UnitType", "UserSpaceOnUse", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/UnitType");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterPrimitiveUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(108, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("color-interpolation-filters");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/ColorInterpolation", "LinearRGB", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/ColorInterpolation");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "colorInterpolation", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(110, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("x");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_COORDINATE_X", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(111, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(112, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("y");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_COORDINATE_Y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(113, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(114, label16);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("width");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "WIDTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(115, label17);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(116, label18);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("height");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "HEIGHT", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(117, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "coercePercentageToCorrectUnit", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(118, label20);
methodVisitor.visitInsn(RETURN);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLocalVariable("filterPrimitive", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive;", null, label6, label7, 4);
methodVisitor.visitLocalVariable("child", "Lcom/github/weisj/jsvg/rh/nodes/SVGNode;", null, label5, label7, 3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label0, label21, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label21, 1);
methodVisitor.visitMaxs(5, 5);
methodVisitor.visitEnd();
}
}
}
private static final class Part2 implements Opcodes {
final ClassWriter classWriter;
Part2(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createFilterBounds", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/impl/ElementBounds;)Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterBounds;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "com/github/weisj/jsvg/rh/nodes/filter/IllegalFilterStateException");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(122, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitVarInsn(ALOAD, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(123, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "boundingBox", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "x", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(122, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/UnitType", "computeViewBounds", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/geometry/size/Length;)Ljava/awt/geom/Rectangle2D$Double;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(124, label6);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(125, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "clipBounds", "()Ljava/awt/geom/Rectangle2D;", true);
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(126, label7);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/geom/Rectangle2D$Double"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "NO_CLIP_BOUNDS", "Ljava/awt/geom/Rectangle2D$Double;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D$Double", "getBounds2D", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/awt/geom/Rectangle2D"});
methodVisitor.visitVarInsn(ASTORE, 5);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(128, label10);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterPrimitiveUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitVarInsn(ALOAD, 3);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(129, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "boundingBox", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/UnitType;Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(131, label12);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "geometryBox", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "createIntersection", "(Ljava/awt/geom/Rectangle2D;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(132, label13);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D$Double", "createIntersection", "(Ljava/awt/geom/Rectangle2D;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(134, label14);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "isEmpty", "()Z", false);
Label label15 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label15);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(136, label15);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/Filter", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "java/awt/geom/Rectangle2D", "java/awt/geom/Rectangle2D"}, 0, new Object[] {});
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(137, label16);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)V", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(138, label17);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitInvokeDynamicInsn("apply", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;)Ljava/util/function/BiFunction;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "lambda$createFilterBounds$0", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false), Type.getType("(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "transform", "(Ljava/util/function/BiFunction;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(143, label18);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(144, label19);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "SourceGraphic", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(145, label20);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "SourceAlpha", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(147, label21);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "children", "()Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitFrame(Opcodes.F_FULL, 13, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/Filter", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "java/awt/geom/Rectangle2D", "java/awt/geom/Rectangle2D", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "java/util/Iterator"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label23 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label23);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/SVGNode");
methodVisitor.visitVarInsn(ASTORE, 13);
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(149, label0);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive");
methodVisitor.visitVarInsn(ASTORE, 14);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(150, label24);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive", "layoutFilter", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)V", true);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(153, label1);
Label label25 = new Label();
methodVisitor.visitJumpInsn(GOTO, label25);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(151, label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 14, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/Filter", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "java/awt/geom/Rectangle2D", "java/awt/geom/Rectangle2D", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "java/util/Iterator", "com/github/weisj/jsvg/rh/nodes/SVGNode"}, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/IllegalFilterStateException"});
methodVisitor.visitVarInsn(ASTORE, 14);
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(154, label25);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label22);
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(156, label23);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(157, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "get", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "INITIAL", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;");
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(158, label27);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "resolve", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(160, label28);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "clipBoundsEscapeInsets", "()Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", false);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(161, label29);
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data", "bounds", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 13);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(162, label30);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "grow", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "createIntersection", "(Ljava/awt/geom/Rectangle2D;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 14);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(163, label31);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "adjustForAliasing", "(Ljava/awt/geom/Rectangle2D;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitInsn(POP);
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(165, label32);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterBounds");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/ElementBounds", "boundingBox", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterBounds", "<init>", "(Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$1;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLocalVariable("filterPrimitive", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive;", null, label24, label1, 14);
methodVisitor.visitLocalVariable("child", "Lcom/github/weisj/jsvg/rh/nodes/SVGNode;", null, label0, label25, 13);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label3, label33, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label3, label33, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label3, label33, 2);
methodVisitor.visitLocalVariable("elementBounds", "Lcom/github/weisj/jsvg/rh/renderer/impl/ElementBounds;", null, label3, label33, 3);
methodVisitor.visitLocalVariable("filterRegion", "Ljava/awt/geom/Rectangle2D$Double;", null, label6, label33, 4);
methodVisitor.visitLocalVariable("graphicsClipBounds", "Ljava/awt/geom/Rectangle2D;", null, label10, label33, 5);
methodVisitor.visitLocalVariable("filterLayoutContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label12, label33, 6);
methodVisitor.visitLocalVariable("clippedElementBounds", "Ljava/awt/geom/Rectangle2D;", null, label13, label33, 7);
methodVisitor.visitLocalVariable("effectiveFilterRegion", "Ljava/awt/geom/Rectangle2D;", null, label14, label33, 8);
methodVisitor.visitLocalVariable("elementLayoutBounds", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label16, label33, 9);
methodVisitor.visitLocalVariable("clippedElementLayoutBounds", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label17, label33, 10);
methodVisitor.visitLocalVariable("sourceDependentBounds", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label18, label33, 11);
methodVisitor.visitLocalVariable("clipHeuristic", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label28, label33, 12);
methodVisitor.visitLocalVariable("insets", "Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;", null, label29, label33, 13);
methodVisitor.visitLocalVariable("clipHeuristicBounds", "Ljava/awt/geom/Rectangle2D;", null, label31, label33, 14);
methodVisitor.visitMaxs(7, 15);
methodVisitor.visitEnd();
}
}
}
private static final class Part3 implements Opcodes {
final ClassWriter classWriter;
Part3(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "applyFilter", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo;)Ljava/awt/image/BufferedImage;", null, null);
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
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "com/github/weisj/jsvg/rh/nodes/filter/IllegalFilterStateException");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(170, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "access$100", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo;)Lcom/github/weisj/jsvg/rh/util/BlittableImage;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/util/BlittableImage", "image", "()Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getSource", "()Ljava/awt/image/ImageProducer;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(172, label4);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "filterPrimitiveUnits", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "colorInterpolation", "Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;");
methodVisitor.visitVarInsn(ALOAD, 1);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(173, label5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "renderingHints", "()Ljava/awt/RenderingHints;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo;Lcom/github/weisj/jsvg/rh/attributes/UnitType;Lcom/github/weisj/jsvg/rh/attributes/ColorInterpolation;Ljava/awt/RenderingHints;)V", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(175, label6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/ImageProducerChannel");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/ImageProducerChannel", "<init>", "(Ljava/awt/image/ImageProducer;)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(176, label7);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "SourceGraphic", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(177, label8);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/lang/Object;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(178, label9);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "resultChannels", "()Lcom/github/weisj/jsvg/rh/nodes/filter/ChannelStorage;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "SourceAlpha", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitInvokeDynamicInsn("get", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;)Ljava/util/function/Supplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "lambda$applyFilter$1", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false), Type.getType("()Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/ChannelStorage", "addResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;Ljava/util/function/Supplier;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(181, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "children", "()Ljava/util/List;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/List", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/Filter", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "java/awt/image/ImageProducer", "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "com/github/weisj/jsvg/rh/nodes/filter/Channel", "java/util/Iterator"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label12 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label12);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/SVGNode");
methodVisitor.visitVarInsn(ASTORE, 8);
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(183, label0);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive");
methodVisitor.visitVarInsn(ASTORE, 9);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(184, label13);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive", "applyFilter", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", true);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(188, label1);
Label label14 = new Label();
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(185, label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/Filter", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "java/awt/image/ImageProducer", "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "com/github/weisj/jsvg/rh/nodes/filter/Channel", "java/util/Iterator", "com/github/weisj/jsvg/rh/nodes/SVGNode"}, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/IllegalFilterStateException"});
methodVisitor.visitVarInsn(ASTORE, 9);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(187, label15);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "LOGGER", "Lcom/github/weisj/jsvg/rh/logging/Logger;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/Logger$Level", "INFO", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;");
methodVisitor.visitLdcInsn("Exception during filter");
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/logging/Logger", "log", "(Lcom/github/weisj/jsvg/rh/logging/Logger$Level;Ljava/lang/String;Ljava/lang/Throwable;)V", true);
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(190, label14);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label11);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(192, label12);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "getChannel", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/filter/Channel");
methodVisitor.visitVarInsn(ASTORE, 7);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(193, label16);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/Channel", "toBufferedImageNonAliased", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/image/BufferedImage;", true);
methodVisitor.visitInsn(ARETURN);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLocalVariable("filterPrimitive", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive;", null, label13, label1, 9);
methodVisitor.visitLocalVariable("e", "Lcom/github/weisj/jsvg/rh/nodes/filter/IllegalFilterStateException;", null, label15, label14, 9);
methodVisitor.visitLocalVariable("child", "Lcom/github/weisj/jsvg/rh/nodes/SVGNode;", null, label0, label14, 8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label3, label17, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label3, label17, 1);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label3, label17, 2);
methodVisitor.visitLocalVariable("filterInfo", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo;", null, label3, label17, 3);
methodVisitor.visitLocalVariable("producer", "Ljava/awt/image/ImageProducer;", null, label4, label17, 4);
methodVisitor.visitLocalVariable("filterContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label6, label17, 5);
methodVisitor.visitLocalVariable("sourceChannel", "Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, label7, label17, 6);
methodVisitor.visitLocalVariable("result", "Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, label16, label17, 7);
methodVisitor.visitMaxs(6, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "acceptChild", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/nodes/SVGNode;)Z", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(198, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitTypeInsn(INSTANCEOF, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/ContainerNode", "acceptChild", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/nodes/SVGNode;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("id", "Ljava/lang/String;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("node", "Lcom/github/weisj/jsvg/rh/nodes/SVGNode;", null, label0, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$applyFilter$1", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(179, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/Filter$SourceAlphaChannel");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/Channel", "alphaChannel", "()Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/Channel", "producer", "()Ljava/awt/image/ImageProducer;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter$SourceAlphaChannel", "<init>", "(Ljava/awt/image/ImageProducer;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("sourceChannel", "Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$createFilterBounds$0", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags", "operatesOnWholeFilterRegion", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(140, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(141, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "resolve", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;)Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(139, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("clippedElementLayoutBounds", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("data", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$Data;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("flags", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds$ComputeFlags;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
}
}
private static final class Part4 implements Opcodes {
final ClassWriter classWriter;
Part4(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;"));
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogFactory", "createLogger", "(Ljava/lang/Class;)Lcom/github/weisj/jsvg/rh/logging/Logger;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "LOGGER", "Lcom/github/weisj/jsvg/rh/logging/Logger;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("-10.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_COORDINATE_X", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(66, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("-10.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_COORDINATE_Y", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(67, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("120.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(68, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("120.0"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "DEFAULT_FILTER_HEIGHT", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(69, label5);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Rectangle2D$Double");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(new Double("-5.992310449541053E307"));
methodVisitor.visitLdcInsn(new Double("-5.992310449541053E307"));
methodVisitor.visitLdcInsn(new Double("1.1984620899082105E308"));
methodVisitor.visitLdcInsn(new Double("1.1984620899082105E308"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Rectangle2D$Double", "<init>", "(DDDD)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter", "NO_CLIP_BOUNDS", "Ljava/awt/geom/Rectangle2D$Double;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(10, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
