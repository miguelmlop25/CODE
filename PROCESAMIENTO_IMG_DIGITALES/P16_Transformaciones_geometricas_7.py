import cv2

img1 = cv2.imread('C:/Users/migue/Downloads/imagen1.jpg')
img2 = cv2.imread('C:/Users/migue/Downloads/imagen2.jpg')

print(img1.shape)
print(img2.shape)

cv2.waitKey(0)
cv2.destroyAllWindows()